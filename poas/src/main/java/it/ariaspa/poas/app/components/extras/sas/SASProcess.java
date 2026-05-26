package it.ariaspa.poas.app.components.extras.sas;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.sas.iom.SAS.IDataService;
import com.sas.iom.SAS.ILanguageService;
import com.sas.iom.SAS.IWorkspace;
import com.sas.iom.SAS.IWorkspaceHelper;
import com.sas.rio.MVAConnection;
import com.sas.services.connection.BridgeServer;
import com.sas.services.connection.ConnectionFactoryConfiguration;
import com.sas.services.connection.ConnectionFactoryInterface;
import com.sas.services.connection.ConnectionFactoryManager;
import com.sas.services.connection.ConnectionInterface;
import com.sas.services.connection.ManualConnectionFactoryConfiguration;
import com.sas.services.connection.Server;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SASParameterConstants;
import it.ariaspa.poas.app.generals.utils.SASUtils;
import it.ariaspa.poas.model.generals.queries.ProceduraResultSql;
import it.ariaspa.poas.spring.dto.ProceduraDto;
import it.ariaspa.poas.spring.services.IProceduraService;

@Component
@Scope(scopeName=ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class SASProcess {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private IProceduraService proceduraService;
	
	public SASProcess() {}
	
	public Integer execute(String codiceProcedura, Map<String, String> parameters) throws Exception {
		return execute(codiceProcedura, null, null, parameters);
	}
	
	public Integer execute(String codiceProcedura, String scriptPreExecute, String scriptPostExecute, Map<String, String> parameters) throws Exception {
		ConnectionInterface connectionInterface = null;
		IWorkspace iWorkspace = null;
		Connection connection = null;
		
		try {
			String hostWorkspace = environment.getProperty(PropertyConstants.PROPERTY_SAS_WORKSPACE_HOST);
			int portWorkspace = Integer.parseInt(environment.getProperty(PropertyConstants.PROPERTY_SAS_WORKSPACE_PORT));
			String usernameWorkspace = environment.getProperty(PropertyConstants.PROPERTY_SAS_WORKSPACE_USERNAME);
			String passwordWorkspace = environment.getProperty(PropertyConstants.PROPERTY_SAS_WORKSPACE_PASSWORD);
			String pathScript = environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_SCRIPT);
			
			Server server = new BridgeServer(Server.CLSID_SAS, hostWorkspace, portWorkspace);
			ConnectionFactoryConfiguration connectionFactoryConfiguration = new ManualConnectionFactoryConfiguration(server);
			
			ConnectionFactoryManager connectionFactoryManager = new ConnectionFactoryManager();
			ConnectionFactoryInterface connectionFactoryInterface = connectionFactoryManager.getFactory(connectionFactoryConfiguration);
			connectionInterface = connectionFactoryInterface.getConnection(usernameWorkspace, passwordWorkspace);
			
			org.omg.CORBA.Object object = connectionInterface.getObject();
			iWorkspace = IWorkspaceHelper.narrow(object);
			
			ProceduraDto proceduraDto = proceduraService.getProceduraByCodiceProcedura(codiceProcedura);
			String include = proceduraDto.getInclude();
			String macro = proceduraDto.getMacro();
			
			ILanguageService iLanguageService = iWorkspace.LanguageService();
			
			if (StringUtils.isNotEmpty(scriptPreExecute)) {
				logger.info("Pre-esecuzione: " + scriptPreExecute);
				iLanguageService.Submit(scriptPreExecute);
			}
			
			iLanguageService.Submit(SASUtils.substituteIncludeParam(include, SASParameterConstants.PARAMETER_PATH, pathScript));
			logger.info("Esecuzione dell'istruzione: " + SASUtils.substituteIncludeParam(include, SASParameterConstants.PARAMETER_PATH, pathScript));
			
			iLanguageService.Submit(SASUtils.substituteMacroParams(macro, parameters));
			logger.info("Esecuzione dell'istruzione: " + SASUtils.substituteMacroParams(macro, parameters));
			
			if (StringUtils.isNotEmpty(scriptPostExecute)) {
				logger.info("Post-esecuzione: " + scriptPostExecute);
				iLanguageService.Submit(scriptPostExecute);
			}
			
			IDataService iDataService = iWorkspace.DataService();
			connection = new MVAConnection(iDataService, new Properties());
			Statement statement = connection.createStatement();
			
			Integer result = Integer.valueOf(0);
			ResultSet resultSet = statement.executeQuery(ProceduraResultSql.SQL_QUERY_RESULT);
			if (resultSet.next()) result = Integer.valueOf(resultSet.getInt(1));
			
			logger.info("L'esecuzione della procedura risulta terminata con SYSCC: " + result);
			
			return result;
		} catch (Throwable exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_PROCEDURE_EXECUTE));
		} finally {
			if (connection != null) connection.close();
			if (iWorkspace != null) iWorkspace.Close();
			if (connectionInterface != null) connectionInterface.close();
		}
	}
}