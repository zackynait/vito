package it.ariaspa.poas.app.generals.converters;

import java.util.Date;
import java.util.Objects;

import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.dozer.CustomConverter;

import it.ariaspa.poas.app.generals.constants.GenericConstants;

public class DateConverter implements CustomConverter {
	@Override
	public Object convert(Object destination, Object source, Class<?> destinationClass, Class<?> sourceClass) {
		try {
			if (Objects.nonNull(sourceClass) && source instanceof Date) {
				return DateFormatUtils.format((Date) source, GenericConstants.FORMAT_DATE_DEFAULT);
			} else if (Objects.nonNull(sourceClass) && source instanceof String) {
				return DateUtils.parseDate((String) source, GenericConstants.FORMAT_DATE_DEFAULT);
			}
		} catch (Exception exception) {}
		
		return null;
	}
}