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
import it.ariaspa.poas.model.dao.ICoperturaDipartimentoGestionaleDao;
import it.ariaspa.poas.model.entities.CoperturaDipartimentoGestionale;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.model.generals.fields.CoperturaDipartimentoGestionaleField;
import it.ariaspa.poas.model.generals.fields.RilevazioneField;
import it.ariaspa.poas.model.generals.fields.RilevazionePianoOrganizzativoField;

@Repository
public class CoperturaDipartimentoGestionaleDao extends GenericDao implements ICoperturaDipartimentoGestionaleDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public CoperturaDipartimentoGestionale getCoperturaByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<CoperturaDipartimentoGestionale> criteriaQuery = criteriaBuilder.createQuery(CoperturaDipartimentoGestionale.class);

			Root<CoperturaDipartimentoGestionale> root_CoperturaDipartimentoGestionale = criteriaQuery.from(CoperturaDipartimentoGestionale.class);
			criteriaQuery.where(
				criteriaBuilder.and(criteriaBuilder.equal(root_CoperturaDipartimentoGestionale.get(CoperturaDipartimentoGestionaleField.FIELD_KEY), key))
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public void modify(CoperturaDipartimentoGestionale coperturaDipartimentoGestionale) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			coperturaDipartimentoGestionale = (CoperturaDipartimentoGestionale) session.merge(coperturaDipartimentoGestionale);

			session.saveOrUpdate(coperturaDipartimentoGestionale);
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
			CriteriaDelete<CoperturaDipartimentoGestionale> criteriaDelete = criteriaBuilder.createCriteriaDelete(CoperturaDipartimentoGestionale.class);

			Root<CoperturaDipartimentoGestionale> root_CoperturaDipartimentoGestionale = criteriaDelete.from(CoperturaDipartimentoGestionale.class);

			Subquery<String> subQuery_RilevazionePianoOrganizzativo = criteriaDelete.subquery(String.class);
			Root<RilevazionePianoOrganizzativo> root_RilevazionePianoOrganizzativo = subQuery_RilevazionePianoOrganizzativo.from(RilevazionePianoOrganizzativo.class);

			subQuery_RilevazionePianoOrganizzativo.select(root_RilevazionePianoOrganizzativo.get(RilevazioneField.FIELD_KEY));
			subQuery_RilevazionePianoOrganizzativo.where(
				criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_KEY), key),
				criteriaBuilder.equal(root_RilevazionePianoOrganizzativo.get(RilevazionePianoOrganizzativoField.FIELD_KEY), root_CoperturaDipartimentoGestionale.get(CoperturaDipartimentoGestionaleField.FIELD_RILEVAZIONE_PIANO_ORGANIZZATIVO).get(RilevazionePianoOrganizzativoField.FIELD_KEY))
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