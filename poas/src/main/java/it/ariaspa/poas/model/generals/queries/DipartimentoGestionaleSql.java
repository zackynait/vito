package it.ariaspa.poas.model.generals.queries;

public interface DipartimentoGestionaleSql {
	public static final String SQL_QUERY_NUMERO_UNITA_ORGANIZZATIVE = "(SELECT COUNT(*) FROM PS_UNITA_ORGANIZZATIVA_T UORG WHERE UORG.UORG_POAS_KEY=DIPGEST_POAS_KEY AND UORG.UORG_DIPGEST_COD=DIPGEST_COD)";
}