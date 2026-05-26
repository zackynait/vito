package it.ariaspa.poas.model.dao.impl;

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
import it.ariaspa.poas.model.dao.IDipartimentoFunzionaleFunzioneDao;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleFunzione;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleFunzioneField;
import it.ariaspa.poas.model.generals.fields.FunzioneField;

@Repository
public class DipartimentoFunzionaleFunzioneDao extends GenericDao implements IDipartimentoFunzionaleFunzioneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public DipartimentoFunzionaleFunzione getDipartimentoFunzionaleFunzioneByNaturalId(String keyDipartimentoFunzionale, String keyFunzione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DipartimentoFunzionaleFunzione> criteriaQuery = criteriaBuilder.createQuery(DipartimentoFunzionaleFunzione.class);

			Root<DipartimentoFunzionaleFunzione> root_DipartimentoFunzionaleFunzione = criteriaQuery.from(DipartimentoFunzionaleFunzione.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DipartimentoFunzionaleFunzione.get(DipartimentoFunzionaleFunzioneField.FIELD_DIPARTIMENTO_FUNZIONALE).get(DipartimentoFunzionaleField.FIELD_KEY), keyDipartimentoFunzionale),
				criteriaBuilder.equal(root_DipartimentoFunzionaleFunzione.get(DipartimentoFunzionaleFunzioneField.FIELD_FUNZIONE).get(FunzioneField.FIELD_KEY), keyFunzione)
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