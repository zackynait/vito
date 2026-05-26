package it.ariaspa.poas.app.generals.utils;

import java.util.Map;

import org.apache.commons.lang3.RegExUtils;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.app.generals.constants.GenericConstants;

public class SASUtils {
	public static String substituteIncludeParam(String include, String parameterName, String parameterValue) throws Exception {
		return RegExUtils.replaceAll(include, parameterName, parameterValue);
	}
	
	public static String substituteMacroParams(String macro, Map<String, String> parametri) throws Exception {
		StringBuffer buffer = new StringBuffer(macro);
		
		String[] arguments = StringUtils.splitByWholeSeparatorPreserveAllTokens(StringUtils.deleteWhitespace(StringUtils.substringBetween(macro, GenericConstants.FLAG_ROUND_BRACKET_OPEN, GenericConstants.FLAG_ROUND_BRACKET_CLOSE)), GenericConstants.FLAG_COMMA);
		for (int count=0; count<arguments.length; count++) {
			buffer = new StringBuffer(StringUtils.replace(buffer.toString(), arguments[count], parametri.get(arguments[count])));
		}
		
		return buffer.toString();
	}
}