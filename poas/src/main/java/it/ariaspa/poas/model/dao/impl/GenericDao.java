package it.ariaspa.poas.model.dao.impl;

import java.text.MessageFormat;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;

import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IGenericDao;

public class GenericDao implements IGenericDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Autowired
	protected Environment environment;

	@Autowired
	@Qualifier(value=SpringConstants.BEAN_ORACLE_SESSION_FACTORY)
	protected SessionFactory sessionFactory;

	@Override
	public String getMessageByKey(String key) {
		try {
			return MessageFormat.format(environment.getProperty(key), (Object[]) new String[] {});
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public String getMessageByKey(String key, String[] args) {
		try {
			return MessageFormat.format(environment.getProperty(key), (Object[]) args);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}