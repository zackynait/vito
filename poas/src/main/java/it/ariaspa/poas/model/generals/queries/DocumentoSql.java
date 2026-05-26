package it.ariaspa.poas.model.generals.queries;

public interface DocumentoSql {
	public static final String SQL_QUERY_NUMERO_OCCORRENZE_PIANI_ORGANIZZATIVI = "(SELECT COUNT(*) FROM PS_POAS_DOCUMENTO_T POAS_DOCUMENTO WHERE POAS_DOCUMENTO.PD_DOCUMENTO_KEY=DOCUMENTO_KEY)";
}