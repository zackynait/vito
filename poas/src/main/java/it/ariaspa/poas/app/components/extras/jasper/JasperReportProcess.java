package it.ariaspa.poas.app.components.extras.jasper;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;

import javax.servlet.ServletConfig;
import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.GlobalConstants;
import it.ariaspa.poas.app.generals.constants.JasperReportParameterConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsReportConfiguration;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

@Component
@Scope(scopeName=ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class JasperReportProcess {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Environment environment;
	@Autowired
	private ServletConfig servletConfig;
	@Autowired
	private DataSource dataSource;
	
	public JasperReportProcess() {}
	
	public Integer execute(Map<String, Object> globalParameters, Map<String, Object> jasperReportParameters) throws Exception {
		try {
			String path = globalParameters.get(GlobalConstants.PARAMETER_TEMPLATE_PATH).toString();
			String[] sources = StringUtils.split(globalParameters.get(GlobalConstants.PARAMETER_TEMPLATE_SOURCES).toString(), GenericConstants.FLAG_SEMICOLON);
			
			JasperReport jasperReport = null;
			for (int count=0; count<sources.length; count++) {
				if (count == 0) {
					InputStream inputStreamReport = servletConfig.getServletContext().getResourceAsStream(StringUtils.join(path, sources[count]));
					jasperReport = JasperCompileManager.compileReport(inputStreamReport);
				} else {
			        InputStream inputStreamSubReport = servletConfig.getServletContext().getResourceAsStream(StringUtils.join(path, sources[count]));
			        JasperReport jasperSubReport = JasperCompileManager.compileReport(inputStreamSubReport);
			        jasperReportParameters.put(JasperReportParameterConstants.PARAMETER_SUBREPORT + StringUtils.leftPad(Integer.toString(count), 2, Integer.toString(0)), jasperSubReport);
				}
			}
			
			JasperPrint jasperPrint = null;
			if (Objects.nonNull(globalParameters.get(GlobalConstants.PARAMETER_DATASOURCE))) {
				JRBeanCollectionDataSource collectionDataSource = new JRBeanCollectionDataSource((Collection<?>) globalParameters.get(GlobalConstants.PARAMETER_DATASOURCE));
				jasperPrint = JasperFillManager.fillReport(jasperReport, jasperReportParameters, collectionDataSource);
			} else {
				jasperPrint = JasperFillManager.fillReport(jasperReport, jasperReportParameters, dataSource.getConnection());
			}

			if (StringUtils.endsWithIgnoreCase(GenericConstants.FILE_EXTENSION_PDF, globalParameters.get(GlobalConstants.PARAMETER_EXPORTER_TYPE).toString())) {
				JRPdfExporter pdfExporter = new JRPdfExporter();
				pdfExporter.setExporterInput(new SimpleExporterInput(jasperPrint));
				if (globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM) instanceof ByteArrayOutputStream)
					pdfExporter.setExporterOutput(new SimpleOutputStreamExporterOutput((ByteArrayOutputStream) globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM)));
				else if (globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM) instanceof File)
					pdfExporter.setExporterOutput(new SimpleOutputStreamExporterOutput((File) globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM)));
				pdfExporter.exportReport();
			} else if (StringUtils.endsWithIgnoreCase(GenericConstants.FILE_EXTENSION_XLSX, globalParameters.get(GlobalConstants.PARAMETER_EXPORTER_TYPE).toString())) {
				SimpleXlsxReportConfiguration simpleXlsxConfiguration = new SimpleXlsxReportConfiguration();
				simpleXlsxConfiguration.setDetectCellType(true);
				
				JRXlsxExporter xlsxExporter = new JRXlsxExporter();
				xlsxExporter.setConfiguration(simpleXlsxConfiguration);
				xlsxExporter.setExporterInput(new SimpleExporterInput(jasperPrint));
				if (globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM) instanceof ByteArrayOutputStream)
					xlsxExporter.setExporterOutput(new SimpleOutputStreamExporterOutput((ByteArrayOutputStream) globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM)));
				else if (globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM) instanceof File)
					xlsxExporter.setExporterOutput(new SimpleOutputStreamExporterOutput((File) globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM)));
				xlsxExporter.exportReport();
			} else if (StringUtils.endsWithIgnoreCase(GenericConstants.FILE_EXTENSION_XLS, globalParameters.get(GlobalConstants.PARAMETER_EXPORTER_TYPE).toString())) {
				SimpleXlsReportConfiguration simpleXlsConfiguration = new SimpleXlsReportConfiguration();
				simpleXlsConfiguration.setDetectCellType(true);
				
				JRXlsExporter xlsExporter = new JRXlsExporter();
				xlsExporter.setConfiguration(simpleXlsConfiguration);
				xlsExporter.setExporterInput(new SimpleExporterInput(jasperPrint));
				if (globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM) instanceof ByteArrayOutputStream)
					xlsExporter.setExporterOutput(new SimpleOutputStreamExporterOutput((ByteArrayOutputStream) globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM)));
				else if (globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM) instanceof File)
					xlsExporter.setExporterOutput(new SimpleOutputStreamExporterOutput((File) globalParameters.get(GlobalConstants.PARAMETER_OUTPUTSTREAM)));
				xlsExporter.exportReport();
			} else throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_FORMATO_UNFOUND));			

			logger.info("L'esecuzione della procedura risulta terminata con successo.");
			
			return Integer.valueOf(1);
		} catch (ApplicationException exception) {
			logger.warn(exception.getMessage());
			throw exception;
		} catch (Throwable exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ApplicationException(environment.getProperty(PropertyConstants.PROPERTY_MESSAGE_ERROR_PROCEDURE_EXECUTE));
		}
	}
}
