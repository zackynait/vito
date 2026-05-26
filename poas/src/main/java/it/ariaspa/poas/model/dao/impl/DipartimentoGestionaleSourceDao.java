package it.ariaspa.poas.model.dao.impl;

import java.sql.Timestamp;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleSourceDao;
import it.ariaspa.poas.model.entities.DipartimentoGestionaleSource;
import it.ariaspa.poas.model.generals.fields.DipartimentoGestionaleSourceField;
import it.ariaspa.poas.model.generals.fields.DipartimentoGestionaleSourcePKField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;

@Repository
public class DipartimentoGestionaleSourceDao extends GenericDao implements IDipartimentoGestionaleSourceDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<DipartimentoGestionaleSource> getDipartimentiByCodiceTipologiaEnte(String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoGestionaleSource> criteriaQuery = criteriaBuilder.createQuery(DipartimentoGestionaleSource.class);

			Root<DipartimentoGestionaleSource> root_DipartimentoGestionaleSource = criteriaQuery.from(DipartimentoGestionaleSource.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoGestionaleSource.get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte),
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					root_DipartimentoGestionaleSource.get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					root_DipartimentoGestionaleSource.get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_DipartimentoGestionaleSource.get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public DipartimentoGestionaleSource getDipartimentoByNaturalId(String codiceDipartimento, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoGestionaleSource> criteriaQuery = criteriaBuilder.createQuery(DipartimentoGestionaleSource.class);

			Root<DipartimentoGestionaleSource> root_DipartimentoGestionaleSource = criteriaQuery.from(DipartimentoGestionaleSource.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoGestionaleSource.get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_CODICE), codiceDipartimento),
				criteriaBuilder.equal(root_DipartimentoGestionaleSource.get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte),
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					root_DipartimentoGestionaleSource.get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					root_DipartimentoGestionaleSource.get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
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
}