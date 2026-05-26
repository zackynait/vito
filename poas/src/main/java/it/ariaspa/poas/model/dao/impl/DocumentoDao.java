package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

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
import it.ariaspa.poas.model.dao.IDocumentoDao;
import it.ariaspa.poas.model.entities.Documento;
import it.ariaspa.poas.model.entities.Formato;
import it.ariaspa.poas.model.generals.fields.DocumentoField;
import it.ariaspa.poas.model.generals.fields.FormatoField;

@Repository
public class DocumentoDao extends GenericDao implements IDocumentoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getDocumentiByFiltriCount(String descrizioneFilter, String keyFormatoFilter) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<Documento> root_Documento = criteriaQuery.from(Documento.class);
			Join<Documento, Formato> root_Formato = root_Documento.join(DocumentoField.FIELD_FORMATO);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(criteriaBuilder.upper(root_Documento.get(DocumentoField.FIELD_DESCRIZIONE)), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyFormatoFilter))
				predicates.add(criteriaBuilder.equal(root_Formato.get(FormatoField.FIELD_KEY), keyFormatoFilter));

			criteriaQuery.select(criteriaBuilder.countDistinct(root_Documento.get(DocumentoField.FIELD_CODICE)));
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
	public Set<Documento> getDocumentiByFiltri(String descrizioneFilter, String keyFormatoFilter, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Documento> criteriaQuery = criteriaBuilder.createQuery(Documento.class);

			Root<Documento> root_Documento = criteriaQuery.from(Documento.class);
			Join<Documento, Formato> root_Formato = root_Documento.join(DocumentoField.FIELD_FORMATO);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(criteriaBuilder.upper(root_Documento.get(DocumentoField.FIELD_DESCRIZIONE)), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyFormatoFilter))
				predicates.add(criteriaBuilder.equal(root_Formato.get(FormatoField.FIELD_KEY), keyFormatoFilter));

			criteriaQuery.select(root_Documento).distinct(true);
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Documento.get(DocumentoField.FIELD_DESCRIZIONE))
			);

			TypedQuery<Documento> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Documento> getDocumenti() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Documento> criteriaQuery = criteriaBuilder.createQuery(Documento.class);

			Root<Documento> root_Documento = criteriaQuery.from(Documento.class);

			criteriaQuery.select(root_Documento);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Documento.get(DocumentoField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Documento> getDocumentiValidi() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Documento> criteriaQuery = criteriaBuilder.createQuery(Documento.class);

			Root<Documento> root_Documento = criteriaQuery.from(Documento.class);

			criteriaQuery.select(root_Documento);
			criteriaQuery.where(
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date()),
					root_Documento.get(DocumentoField.FIELD_DATA_INIZIO_VALIDITA),
					root_Documento.get(DocumentoField.FIELD_DATA_FINE_VALIDITA)
				)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_Documento.get(DocumentoField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Documento getDocumentoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Documento> criteriaQuery = criteriaBuilder.createQuery(Documento.class);

			Root<Documento> root_Documento = criteriaQuery.from(Documento.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Documento.get(DocumentoField.FIELD_KEY), key)
			);
			
			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (NoResultException exception) {
			logger.warn(exception.getMessage());
			return null;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void insert(Documento documento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			Documento _documento = session.find(Documento.class, documento.getKey());
			if (Objects.nonNull(_documento)) throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_MALE_FOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}));

			session.persist(documento);
			session.flush();
			session.clear();
		} catch (ApplicationException exception) {
			logger.warn(ExceptionUtils.getStackTrace(exception));
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(Documento documento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			Documento _documento = session.find(Documento.class, documento.getKey());
			if (Objects.isNull(_documento)) throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_MALE_UNFOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}));
			
			session.merge(documento);
			session.flush();
			session.clear();
		} catch (ApplicationException exception) {
			logger.warn(ExceptionUtils.getStackTrace(exception));
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void delete(Documento documento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			Documento _documento = session.find(Documento.class, documento.getKey());
			if (Objects.isNull(_documento)) throw new ApplicationException(getMessageByKey(PropertyConstants.PROPERTY_MESSAGE_ERROR_ENTITY_MALE_UNFOUND, new String[] {environment.getProperty(PropertyConstants.PROPERTY_LABEL_DOCUMENTO)}));
			
			session.remove(_documento);
			session.flush();
			session.clear();
		} catch (ApplicationException exception) {
			logger.warn(ExceptionUtils.getStackTrace(exception));
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}