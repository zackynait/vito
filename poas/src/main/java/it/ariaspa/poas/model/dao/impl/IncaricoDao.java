package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.dao.IIncaricoDao;
import it.ariaspa.poas.model.entities.Incarico;
import it.ariaspa.poas.model.entities.IncaricoAzione;
import it.ariaspa.poas.model.generals.fields.AzioneField;
import it.ariaspa.poas.model.generals.fields.IncaricoAzioneField;
import it.ariaspa.poas.model.generals.fields.IncaricoField;

@Repository
public class IncaricoDao extends GenericDao implements IIncaricoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Incarico> getIncarichi(String keyAzione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Incarico> criteriaQuery = criteriaBuilder.createQuery(Incarico.class);

			Subquery<String> subQuery_IncaricoAzione = criteriaQuery.subquery(String.class);
			Root<IncaricoAzione> root_IncaricoAzione = subQuery_IncaricoAzione.from(IncaricoAzione.class);

			subQuery_IncaricoAzione.select(root_IncaricoAzione.get(IncaricoAzioneField.FIELD_INCARICO).get(IncaricoField.FIELD_KEY));
			subQuery_IncaricoAzione.where(
				criteriaBuilder.equal(root_IncaricoAzione.get(IncaricoAzioneField.FIELD_AZIONE).get(AzioneField.FIELD_KEY), keyAzione)
			);

			Root<Incarico> root_Incarico = criteriaQuery.from(Incarico.class);
			criteriaQuery.where(
				root_Incarico.get(IncaricoField.FIELD_KEY).in(subQuery_IncaricoAzione)
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}