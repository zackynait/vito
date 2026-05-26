package it.ariaspa.poas.model.dao.impl;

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
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleUnitaOrganizzativaDao;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleUnitaOrganizzativa;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleUnitaOrganizzativaField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaField;

@Repository
public class DipartimentoFunzionaleUnitaOrganizzativaDao extends GenericDao implements IDipartimentoFunzionaleUnitaOrganizzativaDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<DipartimentoFunzionaleUnitaOrganizzativa> getUnitaOrganizzativeByCriteria(String keyPianoOrganizzativo, String codiceDipartimentoFunzionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionaleUnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionaleUnitaOrganizzativa.class);

			Root<DipartimentoFunzionaleUnitaOrganizzativa> root_DipartimentoFunzionaleUnitaOrganizzativa = criteriaQuery.from(DipartimentoFunzionaleUnitaOrganizzativa.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionaleUnitaOrganizzativa.get(DipartimentoFunzionaleUnitaOrganizzativaField.FIELD_DIPARTIMENTO_FUNZIONALE).get(DipartimentoFunzionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_DipartimentoFunzionaleUnitaOrganizzativa.get(DipartimentoFunzionaleUnitaOrganizzativaField.FIELD_DIPARTIMENTO_FUNZIONALE).get(DipartimentoFunzionaleField.FIELD_CODICE), codiceDipartimentoFunzionale)
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public DipartimentoFunzionaleUnitaOrganizzativa getDipartimentoFunzionaleUnitaOrganizzativaByNaturalId(String keyDipartimentoFunzionale, String keyUnitaOrganizzativa) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionaleUnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionaleUnitaOrganizzativa.class);

			Root<DipartimentoFunzionaleUnitaOrganizzativa> root_DipartimentoFunzionaleUnitaOrganizzativa = criteriaQuery.from(DipartimentoFunzionaleUnitaOrganizzativa.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionaleUnitaOrganizzativa.get(DipartimentoFunzionaleUnitaOrganizzativaField.FIELD_DIPARTIMENTO_FUNZIONALE).get(DipartimentoFunzionaleField.FIELD_KEY), keyDipartimentoFunzionale),
				criteriaBuilder.equal(root_DipartimentoFunzionaleUnitaOrganizzativa.get(DipartimentoFunzionaleUnitaOrganizzativaField.FIELD_UNITA_ORGANIZZATIVA).get(UnitaOrganizzativaField.FIELD_KEY), keyUnitaOrganizzativa)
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