package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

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
import it.ariaspa.poas.model.dao.IDirezioneDao;
import it.ariaspa.poas.model.entities.Direzione;
import it.ariaspa.poas.model.entities.DirezioneTipologiaEnte;
import it.ariaspa.poas.model.generals.fields.DirezioneField;
import it.ariaspa.poas.model.generals.fields.DirezioneTipologiaEnteField;
import it.ariaspa.poas.model.generals.fields.DirezioneTipologiaEntePKField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;

@Repository
public class DirezioneDao extends GenericDao implements IDirezioneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Direzione> getDirezioni(String keyTipologiaEnte) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Direzione> criteriaQuery = criteriaBuilder.createQuery(Direzione.class);

			Root<DirezioneTipologiaEnte> root_DirezioneTipologiaEnte = criteriaQuery.from(DirezioneTipologiaEnte.class);

			criteriaQuery.select(root_DirezioneTipologiaEnte.get(DirezioneTipologiaEnteField.FIELD_DIREZIONE_TIPOLOGIA_ENTE_PK).get(DirezioneTipologiaEntePKField.FIELD_DIREZIONE));
			criteriaQuery.where(
				criteriaBuilder.equal(root_DirezioneTipologiaEnte.get(DirezioneTipologiaEnteField.FIELD_DIREZIONE_TIPOLOGIA_ENTE_PK).get(DirezioneTipologiaEntePKField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnte)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_DirezioneTipologiaEnte.get(DirezioneTipologiaEnteField.FIELD_DIREZIONE_TIPOLOGIA_ENTE_PK).get(DirezioneTipologiaEntePKField.FIELD_DIREZIONE).get(DirezioneField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}