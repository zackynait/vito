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
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaFunzioneDao;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaFunzione;
import it.ariaspa.poas.model.generals.fields.FunzioneSourceField;
import it.ariaspa.poas.model.generals.fields.FunzioneSourcePKField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaFunzioneField;

@Repository
public class UnitaOrganizzativaFunzioneDao extends GenericDao implements IUnitaOrganizzativaFunzioneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public UnitaOrganizzativaFunzione getUnitaOrganizzativaFunzioneByNaturalId(String keyUnitaOrganizzativa, String codiceFunzioneSource) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativaFunzione> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativaFunzione.class);

			Root<UnitaOrganizzativaFunzione> root_UnitaOrganizzativaFunzione = criteriaQuery.from(UnitaOrganizzativaFunzione.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UnitaOrganizzativaFunzione.get(UnitaOrganizzativaFunzioneField.FIELD_UNITA_ORGANIZZATIVA).get(UnitaOrganizzativaField.FIELD_KEY), keyUnitaOrganizzativa),
				criteriaBuilder.equal(root_UnitaOrganizzativaFunzione.get(UnitaOrganizzativaFunzioneField.FIELD_FUNZIONE_SOURCE).get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_CODICE), codiceFunzioneSource)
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