package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IContattoDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.Contatto;
import it.ariaspa.poas.model.generals.fields.ConfigField;
import it.ariaspa.poas.model.generals.fields.ContattoField;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.TipologiaContattoField;

@Repository
public class ContattoDao extends GenericDao implements IContattoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getContattiPresentiCount(String keyEnte, String codiceTipologiaContattoTrascodificato) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Subquery<String> subQuery_Config = criteriaQuery.subquery(String.class);
			Root<Config> root_Config = subQuery_Config.from(Config.class);

			subQuery_Config.select(root_Config.get(ConfigField.FIELD_CODICE_RIFERIMENTO));
			subQuery_Config.where(
				criteriaBuilder.equal(root_Config.get(ConfigField.FIELD_CODICE), codiceTipologiaContattoTrascodificato)
			);

			Root<Contatto> root_Contatto = criteriaQuery.from(Contatto.class);
			criteriaQuery.select(criteriaBuilder.count(root_Contatto));
			criteriaQuery.where(
				criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnte),
				criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_TIPOLOGIA_CONTATTO).get(TipologiaContattoField.FIELD_KEY), subQuery_Config)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_INFO_RESULT_UNFOUND));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Long getContattiByFiltriCount(String keyEnteFilter, String nomeFilter, String cognomeFilter) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<Contatto> root_Contatto = criteriaQuery.from(Contatto.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(keyEnteFilter)) predicates.add(criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnteFilter));
			if (StringUtils.isNotEmpty(nomeFilter)) predicates.add(criteriaBuilder.like(root_Contatto.get(ContattoField.FIELD_NOME), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(nomeFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(cognomeFilter)) predicates.add(criteriaBuilder.like(root_Contatto.get(ContattoField.FIELD_COGNOME), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(cognomeFilter), GenericConstants.FLAG_PERCENTAGE)));

			criteriaQuery.select(criteriaBuilder.count(root_Contatto));
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_INFO_RESULT_UNFOUND));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Long getContattiByFiltriCount(String keyEnteFilter, String nomeFilter, String cognomeFilter, String keyTipologiaContatto) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<Contatto> root_Contatto = criteriaQuery.from(Contatto.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(nomeFilter)) predicates.add(criteriaBuilder.like(root_Contatto.get(ContattoField.FIELD_NOME), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(nomeFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(cognomeFilter)) predicates.add(criteriaBuilder.like(root_Contatto.get(ContattoField.FIELD_COGNOME), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(cognomeFilter), GenericConstants.FLAG_PERCENTAGE)));
			predicates.add(criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnteFilter));
			predicates.add(criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_TIPOLOGIA_CONTATTO).get(TipologiaContattoField.FIELD_KEY), keyTipologiaContatto));

			criteriaQuery.select(criteriaBuilder.count(root_Contatto));
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_INFO_RESULT_UNFOUND));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Contatto> getContattiByFiltri(String keyEnteFilter, String nomeFilter, String cognomeFilter, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Contatto> criteriaQuery = criteriaBuilder.createQuery(Contatto.class);

			Root<Contatto> root_Contatto = criteriaQuery.from(Contatto.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(keyEnteFilter)) predicates.add(criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnteFilter));
			if (StringUtils.isNotEmpty(nomeFilter)) predicates.add(criteriaBuilder.like(root_Contatto.get(ContattoField.FIELD_NOME), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(nomeFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(cognomeFilter)) predicates.add(criteriaBuilder.like(root_Contatto.get(ContattoField.FIELD_COGNOME), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(cognomeFilter), GenericConstants.FLAG_PERCENTAGE)));

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Contatto.get(ContattoField.FIELD_ENTE).get(EnteField.FIELD_CODICE)),
				criteriaBuilder.asc(root_Contatto.get(ContattoField.FIELD_COGNOME)),
				criteriaBuilder.asc(root_Contatto.get(ContattoField.FIELD_NOME))
			);

			TypedQuery<Contatto> query = session.createQuery(criteriaQuery);
			query.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			query.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(query.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Contatto> getContattiByFiltri(String keyEnteFilter, String nomeFilter, String cognomeFilter, String keyTipologiaContatto, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Contatto> criteriaQuery = criteriaBuilder.createQuery(Contatto.class);

			Root<Contatto> root_Contatto = criteriaQuery.from(Contatto.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(nomeFilter)) predicates.add(criteriaBuilder.like(root_Contatto.get(ContattoField.FIELD_NOME), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(nomeFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(cognomeFilter)) predicates.add(criteriaBuilder.like(root_Contatto.get(ContattoField.FIELD_COGNOME), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(cognomeFilter), GenericConstants.FLAG_PERCENTAGE)));
			predicates.add(criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_ENTE).get(EnteField.FIELD_KEY), keyEnteFilter));
			predicates.add(criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_TIPOLOGIA_CONTATTO).get(TipologiaContattoField.FIELD_KEY), keyTipologiaContatto));

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Contatto.get(ContattoField.FIELD_ENTE).get(EnteField.FIELD_CODICE)),
				criteriaBuilder.asc(root_Contatto.get(ContattoField.FIELD_COGNOME)),
				criteriaBuilder.asc(root_Contatto.get(ContattoField.FIELD_NOME))
			);

			TypedQuery<Contatto> query = session.createQuery(criteriaQuery);
			query.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			query.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(query.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Contatto getContattoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Contatto> criteriaQuery = criteriaBuilder.createQuery(Contatto.class);

			Root<Contatto> root_Contatto = criteriaQuery.from(Contatto.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Contatto.get(ContattoField.FIELD_KEY), key)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_INFO_RESULT_UNFOUND));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void insert(Contatto contatto) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.save(contatto);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(Contatto contatto) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			contatto = (Contatto) session.merge(contatto);

			session.saveOrUpdate(contatto);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(Contatto contatto) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.remove(contatto);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}