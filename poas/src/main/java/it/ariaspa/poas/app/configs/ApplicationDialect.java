package it.ariaspa.poas.app.configs;

import org.hibernate.dialect.Oracle10gDialect;
import org.hibernate.dialect.function.SQLFunctionTemplate;
import org.hibernate.type.TimestampType;

import it.ariaspa.poas.model.generals.procedures.PianoOrganizzativoDocumentoProcedure;

public class ApplicationDialect extends Oracle10gDialect {
	public ApplicationDialect() {
		super();
	    registerFunction(PianoOrganizzativoDocumentoProcedure.FUNCTION_DATA_ULTIMA_MODIFICA, new SQLFunctionTemplate(TimestampType.INSTANCE, PianoOrganizzativoDocumentoProcedure.FUNCTION_SQL_DATA_ULTIMA_MODIFICA));
	}
}