package it.ariaspa.poas.app.generals.constants;

import java.util.Arrays;
import java.util.List;

public final class GenericConstants {
	public static final String PATTERN_INTEGER = "[0-9]*";
	public static final String PATTERN_ALFANUMERIC = "[a-zA-Z0-9_]*";
	public static final String PATTERN_ALFABETIC = "[a-zA-Z]*";
	public static final String PATTERN_DATE = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[012])/((19|2[0-9])[0-9]{2})$";
	public static final String PATTERN_EMAIL = "^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$";
	public static final String PATTERN_CODICE_FISCALE = "[a-zA-Z]{6}[0-9]{2}[a-zA-Z]{1}[0-9]{2}[a-zA-Z]{1}[0-9]{3}[a-zA-Z]{1}";
	
	public static final String COOKIE_NAME_JSESSIONID = "JSESSIONID";
	
	public static final String PATH_XSLT_TEMPLATE_MENU = "/WEB-INF/templates/menu.xslt";
	public static final String PATH_JRXML_TEMPLATE_APP = "/WEB-INF/templates/app/";
	public static final String PATH_JRXML_TEMPLATE_MODULES = "/WEB-INF/templates/modules/";
	public static final String PATH_JRXML_TEMPLATE_REPORTS = "/WEB-INF/templates/reports/";
	public static final String PATH_JRXML_CONTROLLI_EXCEL = "controlli-xls.jrxml";
	public static final String PATH_JRXML_CONTROLLI_PDF = "controlli-pdf.jrxml";
	public static final String PATH_JRXML_GIUSTIFICAZIONI_EXCEL = "giustificazioni-xls.jrxml";
	public static final String PATH_JRXML_GIUSTIFICAZIONI_PDF = "giustificazioni-pdf.jrxml";
	public static final String PATH_JRXML_PIANI_ORGANIZZATIVI = "piani-organizzativi.jrxml";
	public static final String PATH_JRXML_NUOVI_PIANI_ORGANIZZATIVI = "nuovi-piani-organizzativi.jrxml";
	
	public static final String FORMAT_DATE_DEFAULT = "dd/MM/yyyy";
	public static final String FORMAT_DATE_FILENAME = "ddMMMyyyy";
	public static final String FORMAT_TIMESTAMP_DEFAULT = "dd/MM/yyyy HH:mm:ss";
	public static final String FORMAT_TIMESTAMP_FILENAME = "ddMMyyyy_HHmmss";
	
	public static final String TYPE_MODULO_DA_PROTOCOLLARE = "modprot";
	public static final String TYPE_MODULO_DI_QUALITA = "modqual";
	public static final String TYPE_MODULO_PER_ACCREDITAMENTO = "modaccr";
	
	public static final String TYPE_ORACLE_DATE = "DATE";
	public static final String TYPE_ORACLE_INTEGER = "INTEGER";
	public static final String TYPE_ORACLE_VARCHAR = "VARCHAR";
	
	public static final String OPERATION_INSERT = "INSERT";
	public static final String OPERATION_MODIFY = "MODIFY";
	public static final String OPERATION_DELETE = "DELETE";
	public static final String OPERATION_UPLOAD = "UPLOAD";
	public static final String OPERATION_RELOAD = "RELOAD";
	public static final String OPERATION_GENERATE = "GENERATE";
	public static final String OPERATION_SAVE = "SAVE";
	public static final String OPERATION_CONFIRM = "CONFIRM";
	public static final String OPERATION_COPY = "COPY";
	public static final String OPERATION_UNDO = "UNDO";
	
	public static final String MACRO_CATEGORIA_1 = "1";
	public static final String MACRO_CATEGORIA_2 = "2";

	public static final String FORMATO_XLSX = "xlsx";
	public static final String FORMATO_XLS = "xls";
	public static final String FORMATO_PDF = "pdf";
	
	public static final String FILE_EXTENSION_ZIP = ".zip";
	public static final String FILE_EXTENSION_XLSX = ".xlsx";
	public static final String FILE_EXTENSION_XLS = ".xls";
	public static final String FILE_EXTENSION_PDF = ".pdf";
	public static final String FILE_RICEVUTA_PROTOCOLLAZIONE = "Ricevuta_Protocollazione";
	public static final String FILE_CONTROLLI = "Controlli";
	public static final String FILE_GIUSTIFICAZIONI = "Giustificazioni";
	public static final String FILE_PIANI_ORGANIZZATIVI = "Piani_Organizzativi";
	public static final String FILE_REPORT_CREA_PIANO_ORGANIZZATIVO = "Esito";
	
	public static final String ARTICLE_UNA = "una";
	public static final String ARTICLE_DUE = "due";
	
	public static final String FLAG_QUOTE = "'";
	public static final String FLAG_PIPE = "|";
	public static final String FLAG_HASHTAG = "#";
	public static final String FLAG_PERCENTAGE = "%";
	public static final String FLAG_ALL = "ALL";
	public static final String FLAG_Y = "Y";
	public static final String FLAG_N = "N";
	public static final String FLAG_E = "E";
	public static final String FLAG_DB = "db";
	public static final String FLAG_SLASH = "/";
	public static final String FLAG_COMMA = ",";
	public static final String FLAG_SEMICOLON = ";";
	public static final String FLAG_POINT = ".";
	public static final String FLAG_UNDERSCORE = "_";
	public static final String FLAG_ROUND_BRACKET_OPEN = "(";
	public static final String FLAG_ROUND_BRACKET_CLOSE = ")";
	public static final String FLAG_SQUARE_BRACKET_OPEN = "[";
	public static final String FLAG_SQUARE_BRACKET_CLOSE = "]";
	public static final String FLAG_CONCATENE_MINUS = " - ";
	public static final String FLAG_MINUS = "-";
	public static final String FLAG_TYPE_MODAL = "modal";
	public static final String FLAG_TYPE_WORK = "work";
	public static final String FLAG_TYPE_MANUALI = "manuali";
	public static final String FLAG_TYPE_RICEVUTA_PROTOCOLLAZIONE = "ricevuta-protocollazione";
	public static final String FLAG_TYPE_MODULI_PROTOCOLLATI = "moduli-protocollati";
	public static final String FLAG_TYPE_MODULI_DA_PROTOCOLLARE = "moduli-da-protocollare";
	public static final String FLAG_TYPE_MODULI_DI_QUALITA = "moduli-di-qualita";
	public static final String FLAG_TYPE_DELIBERA = "delibera";
	public static final String FLAG_TYPE_ALLEGATI = "allegati";
	public static final List<String> FLAG_TYPES = Arrays.asList(new String[] {FLAG_TYPE_WORK, FLAG_TYPE_DELIBERA, FLAG_TYPE_MODULI_PROTOCOLLATI, FLAG_TYPE_RICEVUTA_PROTOCOLLAZIONE});
	public static final String FLAG_SUCCESS = "SUCCESS";
	public static final String FLAG_WARNING = "WARNING";
	public static final String FLAG_ERROR = "ERROR";
}