package it.ariaspa.poas.model.dao.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleSourceDao;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleSource;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleSourceRel;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleSourceField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleSourcePKField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleSourceRelField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;

@Repository
public class DipartimentoFunzionaleSourceDao extends GenericDao implements IDipartimentoFunzionaleSourceDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<DipartimentoFunzionaleSource> getDipartimentiByCriteria(String codiceCategoria, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionaleSource> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionaleSource.class);

			Root<DipartimentoFunzionaleSourceRel> root_DipartimentoFunzionaleSourceRel = criteriaQuery.from(DipartimentoFunzionaleSourceRel.class);
			Join<DipartimentoFunzionaleSourceRel, DipartimentoFunzionaleSource> join_DipartimentoFunzionaleSourceRel_DipartimentoFunzionaleSource = root_DipartimentoFunzionaleSourceRel.join(DipartimentoFunzionaleSourceRelField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE, JoinType.INNER);

			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_DipartimentoFunzionaleSourceRel.get(DipartimentoFunzionaleSourceRelField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte));
			predicates.add(criteriaBuilder.equal(root_DipartimentoFunzionaleSourceRel.get(DipartimentoFunzionaleSourceRelField.FIELD_CATEGORIA).get(CategoriaField.FIELD_CODICE), codiceCategoria));
			predicates.add(
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					join_DipartimentoFunzionaleSourceRel_DipartimentoFunzionaleSource.get(DipartimentoFunzionaleSourceField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE_PK).get(DipartimentoFunzionaleSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					join_DipartimentoFunzionaleSourceRel_DipartimentoFunzionaleSource.get(DipartimentoFunzionaleSourceField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE_PK).get(DipartimentoFunzionaleSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
			);

			criteriaQuery.select(root_DipartimentoFunzionaleSourceRel.get(DipartimentoFunzionaleSourceRelField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE));
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_DipartimentoFunzionaleSourceRel.get(DipartimentoFunzionaleSourceRelField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE).get(DipartimentoFunzionaleSourceField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE_PK).get(DipartimentoFunzionaleSourcePKField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public DipartimentoFunzionaleSource getDipartimentoByNaturalId(String codiceDipartimentoFunzionale, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionaleSource> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionaleSource.class);

			Root<DipartimentoFunzionaleSourceRel> root_DipartimentoFunzionaleSourceRel = criteriaQuery.from(DipartimentoFunzionaleSourceRel.class);
			Join<DipartimentoFunzionaleSourceRel, DipartimentoFunzionaleSource> join_DipartimentoFunzionaleSourceRel_DipartimentoFunzionaleSource = root_DipartimentoFunzionaleSourceRel.join(DipartimentoFunzionaleSourceRelField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE, JoinType.INNER);

			criteriaQuery.select(root_DipartimentoFunzionaleSourceRel.get(DipartimentoFunzionaleSourceRelField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE)).distinct(true);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionaleSourceRel.get(DipartimentoFunzionaleSourceRelField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE).get(DipartimentoFunzionaleSourceField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE_PK).get(DipartimentoFunzionaleSourcePKField.FIELD_CODICE), codiceDipartimentoFunzionale),
				criteriaBuilder.equal(root_DipartimentoFunzionaleSourceRel.get(DipartimentoFunzionaleSourceRelField.FIELD_CATEGORIA).get(CategoriaField.FIELD_CODICE), codiceCategoria),
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					join_DipartimentoFunzionaleSourceRel_DipartimentoFunzionaleSource.get(DipartimentoFunzionaleSourceField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE_PK).get(DipartimentoFunzionaleSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					join_DipartimentoFunzionaleSourceRel_DipartimentoFunzionaleSource.get(DipartimentoFunzionaleSourceField.FIELD_DIPARTIMENTO_FUNZIONALE_SOURCE_PK).get(DipartimentoFunzionaleSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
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
}