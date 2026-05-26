package it.ariaspa.poas.app.components.executors;

import java.io.File;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.components.extras.jasper.JasperReportProcess;
import it.ariaspa.poas.app.components.extras.sas.SASProcess;
import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.GlobalConstants;
import it.ariaspa.poas.app.generals.constants.JasperReportParameterConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SASParameterConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.impl.ConfigDao;
import it.ariaspa.poas.model.dao.impl.PianoOrganizzativoDocumentoDao;
import it.ariaspa.poas.model.entities.PianoOrganizzativoDocumento;
import it.ariaspa.poas.model.entities.StatoDocumento;

@Component
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class DocumentExecutor {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private ConfigDao configDao;
	@Autowired
	private PianoOrganizzativoDocumentoDao pianoOrganizzativoDocumentoDao;
	@Autowired
	private SASProcess sasProcess;
	@Autowired
	private JasperReportProcess jasperReportProcess;
	
	@Async(value=SpringConstants.BEAN_DOCUMENT_TASK_EXECUTOR)
	public void generate(String keyPianoOrganizzativoDocumento, String username) {
		try {
			PianoOrganizzativoDocumento pianoOrganizzativoDocumento = pianoOrganizzativoDocumentoDao.getPianoOrganizzativoDocumentoByKey(keyPianoOrganizzativoDocumento);
			String keyPianoOrganizzativo = pianoOrganizzativoDocumento.getPianoOrganizzativo().getKey();
			String keyDocumento = pianoOrganizzativoDocumento.getDocumento().getKey();
			String codiceEnviromentTrascodificato = pianoOrganizzativoDocumento.getDocumento().getDocumentoProcedura().getProcedura().getEnviroment().getConfig().getCodice();
			String codiceProcedura = pianoOrganizzativoDocumento.getDocumento().getDocumentoProcedura().getProcedura().getCodice();
			String include = pianoOrganizzativoDocumento.getDocumento().getDocumentoProcedura().getProcedura().getInclude();
			String codiceTipologiaDocumentoTrascodificato = pianoOrganizzativoDocumento.getDocumento().getTipologiaDocumento().getConfig().getCodice();
			String codiceTipologiaCaricamentoTrascodificato = pianoOrganizzativoDocumento.getDocumento().getTipologiaCaricamento().getConfig().getCodice();
			String codiceEnte = pianoOrganizzativoDocumento.getPianoOrganizzativo().getEnte().getCodice();
			String periodo = pianoOrganizzativoDocumento.getPianoOrganizzativo().getTempo().getDescrizione();
			String versione = pianoOrganizzativoDocumento.getPianoOrganizzativo().getVersione().getValore();
			String nomeDocumento = pianoOrganizzativoDocumento.getDocumento().getNome();
			String estensioneDocumento = pianoOrganizzativoDocumento.getDocumento().getFormato().getEstensione();
			
			if (StringUtils.equals(codiceTipologiaCaricamentoTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_GEN)) {
				String uuidProcesso = UUID.randomUUID().toString();

				if (StringUtils.equals(codiceTipologiaDocumentoTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_PROTOCOLLAZIONE) || StringUtils.equals(codiceTipologiaDocumentoTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_QUALITA))
					FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), uuidProcesso));
				else if (StringUtils.equals(codiceTipologiaDocumentoTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_ACCR))
					FileUtils.forceMkdir(new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_PER_ACCREDITAMENTO), uuidProcesso));
				
				if (StringUtils.equals(codiceEnviromentTrascodificato, ConfigConstants.CONFIG_CODICE_ENVIROMENT_JASPER)) {
			        Map<String, Object> jasperReportParameters = new HashMap<>();
			        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_DATA_ELABORAZIONE, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_DEFAULT));
			        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_POAS_KEY, keyPianoOrganizzativo);
			        
			        Map<String, Object> globalParameters = new HashMap<>();
			        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_PATH, GenericConstants.PATH_JRXML_TEMPLATE_MODULES);
			        globalParameters.put(GlobalConstants.PARAMETER_TEMPLATE_SOURCES, include);
			        globalParameters.put(GlobalConstants.PARAMETER_EXPORTER_TYPE, estensioneDocumento);

			        if (StringUtils.equals(codiceTipologiaDocumentoTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_PROTOCOLLAZIONE) || StringUtils.equals(codiceTipologiaDocumentoTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_QUALITA)) {
						String filename = StringUtils.join(uuidProcesso, GenericConstants.FLAG_SLASH, codiceEnte, GenericConstants.FLAG_UNDERSCORE, periodo, GenericConstants.FLAG_UNDERSCORE, versione, GenericConstants.FLAG_UNDERSCORE, nomeDocumento, estensioneDocumento);
						File fileOutput = new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_DA_PROTOCOLLARE), filename);
						
						globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, fileOutput);
			        } else if (StringUtils.equals(codiceTipologiaDocumentoTrascodificato, ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_ACCR)) {
						String filename = StringUtils.join(uuidProcesso, GenericConstants.FLAG_SLASH, codiceEnte, GenericConstants.FLAG_UNDERSCORE, periodo, GenericConstants.FLAG_UNDERSCORE, versione, GenericConstants.FLAG_UNDERSCORE, nomeDocumento, estensioneDocumento);
						File fileOutput = new File(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_FOLDER_MODULI_PER_ACCREDITAMENTO), filename);
						
						globalParameters.put(GlobalConstants.PARAMETER_OUTPUTSTREAM, fileOutput);
			        }
			        
			        Integer result = jasperReportProcess.execute(globalParameters, jasperReportParameters);
					if (result.compareTo(Integer.valueOf(0)) < 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_GENERATE));
				} else if (StringUtils.equals(codiceEnviromentTrascodificato, ConfigConstants.CONFIG_CODICE_ENVIROMENT_SAS)) {
					Map<String, String> sasParameters = new LinkedHashMap<String, String>();
					sasParameters.put(SASParameterConstants.PARAMETER_POAS_KEY, keyPianoOrganizzativo);
					sasParameters.put(SASParameterConstants.PARAMETER_DOCUMENTO_KEY, keyDocumento);
					sasParameters.put(SASParameterConstants.PARAMETER_UUID, uuidProcesso);
					sasParameters.put(SASParameterConstants.PARAMETER_CURRENT_TIMESTAMP, DateFormatUtils.format(System.currentTimeMillis(), GenericConstants.FORMAT_TIMESTAMP_FILENAME));
					sasParameters.put(SASParameterConstants.PARAMETER_USERNAME, username);
					
					Integer result = sasProcess.execute(codiceProcedura, sasParameters);
					if (result.compareTo(Integer.valueOf(4)) > 0) throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_DOCUMENTO_GENERATE));
				} else throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_FORMATO_UNFOUND));
				
				StatoDocumento statoDocumentoFinale = new StatoDocumento();
				statoDocumentoFinale.setKey(configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_STATO_DOCUMENTO_ESEGUITO).getCodiceRiferimento());
				
				pianoOrganizzativoDocumento.setStatoDocumento(statoDocumentoFinale);
				pianoOrganizzativoDocumento.setUuidProcesso(uuidProcesso);
				pianoOrganizzativoDocumento.setDataProcesso(new Timestamp(System.currentTimeMillis()));
				pianoOrganizzativoDocumento.setUtenteProcesso(username);
				pianoOrganizzativoDocumento.setUtenteModifica(username);
				pianoOrganizzativoDocumentoDao.modify(pianoOrganizzativoDocumento);
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			
			try {
				StatoDocumento statoDocumentoFinale = new StatoDocumento();
				statoDocumentoFinale.setKey(configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_STATO_DOCUMENTO_ESEGUITO_CON_ERRORI).getCodiceRiferimento());
				
				PianoOrganizzativoDocumento pianoOrganizzativoDocumento = pianoOrganizzativoDocumentoDao.getPianoOrganizzativoDocumentoByKey(keyPianoOrganizzativoDocumento);
				pianoOrganizzativoDocumento.setStatoDocumento(statoDocumentoFinale);
				pianoOrganizzativoDocumento.setDataProcesso(new Timestamp(System.currentTimeMillis()));
				pianoOrganizzativoDocumento.setUtenteProcesso(username);
				pianoOrganizzativoDocumento.setUtenteModifica(username);
				pianoOrganizzativoDocumentoDao.modify(pianoOrganizzativoDocumento);
			} catch (Throwable throwable) {
				logger.error(ExceptionUtils.getStackTrace(throwable));
			}
		}
	}
}
