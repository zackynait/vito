package it.ariaspa.poas.model.dao.impl;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaDelete;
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
import it.ariaspa.poas.model.dao.ICoperturaUnitaOrganizzativaDao;
import it.ariaspa.poas.model.entities.CoperturaUnitaOrganizzativa;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.model.generals.fields.CoperturaUnitaOrganizzativaField;
import it.ariaspa.poas.model.generals.fields.RilevazioneField;
import it.ariaspa.poas.model.generals.fields.RilevazionePianoOrganizzativoField;

@Repository
public class CoperturaUnitaOrganizzativaDao extends GenericDao implements ICoperturaUnitaOrganizzativaDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public CoperturaUnitaOrganizzativa getCoperturaByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<CoperturaUnitaOrganizzativa> criteriaQuery = criteriaBuilder.createQuery(CoperturaUnitaOrganizzativa.class);

			Root<CoperturaUnitaOrganizzativa> root_CoperturaUnitaOrganizzativa = criteriaQuery.from(CoperturaUnitaOrganizzativa.class);
			criteriaQuery.where(
				criteriaBuilder.and(criteriaBuilder.equal(root_CoperturaUnitaOrganizzativa.get(CoperturaUnitaOrganizzativaField.FIELD_KEY), key))
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(CoperturaUnitaOrganizzativa coperturaUnitaOrganizzativa) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			coperturaUnitaOrganizzativa = (CoperturaUnitaOrganizzativa) session.merge(coperturaUnitaOrganizzativa);

			session.saveOrUpdate(coperturaUnitaOrganizzativa);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void deleteByKeyRilevazionePianoOrganizzativo(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaDelete<CoperturaUnitaOrganizzativa> criteriaDelete = criteriaBuilder.createCriteriaDelete(CoperturaUnitaOrganizzativa.class);

			Root<CoperturaUnitaOrganizzativa> root_CoperturaUnitaOrganizzativa = criteriaDelete.from(CoperturaUnitaOrganizzativa.class);

			Subquery<String> subQuery_RilevazionePianoOrganizzativo = criteriaDelete.subquery(String.class);
			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = subQuery_RilevazionePianoOrganizzativo.from(RilevazionePianoOrganizzativo.class);

			subQuery_RilevazionePianoOrganizzativo.select(root_RilevazionePianoOrganizzativo.get(RilevazioneField.FIELD_KEY));
			subQuery_RilevazionePianoOrganizzativo.where(
				criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_KEY), key),
				criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_KEY), root_CoperturaUnitaOrganizzativa.get(CoperturaUnitaOrganizzativaField.FIELD_RILEVAZIONE_PIANO_ORGANIZZATIVO).get(RilevazionePianoOrganizzativoField.FIELD_KEY))
			);

			criteriaDelete.where(
				criteriaBuilder.exists(subQuery_RilevazionePianoOrganizzativo)
			);

			session.createQuery(criteriaDelete).executeUpdate();
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}