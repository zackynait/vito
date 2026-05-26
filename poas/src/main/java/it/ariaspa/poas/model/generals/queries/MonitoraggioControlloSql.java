package it.ariaspa.poas.model.generals.queries;

public interface MonitoraggioControlloSql {
	public static final String SQL_QUERY_ULTIMO_CONTROLLO = "SELECT * FROM PS_MONITORAGGIO_CONTROLLO_V WHERE MON_CTRL_POAS_KEY = :keyPianoOrganizzativo AND MON_CTRL_FLAG_ULT_CTRL='Y'";
}