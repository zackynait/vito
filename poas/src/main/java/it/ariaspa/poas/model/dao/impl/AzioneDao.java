package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.dao.IAzioneDao;
import it.ariaspa.poas.model.entities.Azione;
import it.ariaspa.poas.model.entities.AzioneLivello1;
import it.ariaspa.poas.model.entities.AzioneLivello2;
import it.ariaspa.poas.model.entities.AzioneRel;
import it.ariaspa.poas.model.generals.fields.AzioneField;
import it.ariaspa.poas.model.generals.fields.AzioneLivello1Field;
import it.ariaspa.poas.model.generals.fields.AzioneLivello2Field;
import it.ariaspa.poas.model.generals.fields.AzioneRelField;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;

@Repository
public class AzioneDao extends GenericDao implements IAzioneDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Azione> getAzioni(String keyTipologiaEnte, String keyCategoria) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Azione> criteriaQuery = criteriaBuilder.createQuery(Azione.class);

			Root<AzioneLivello2> root_AzioneLivello2 = criteriaQuery.from(AzioneLivello2.class);
			Join<AzioneLivello1, AzioneLivello2> join_AzioneLivello1_AzioneLivello2 = root_AzioneLivello2.join(AzioneLivello2Field.FIELD_AZIONE_LIVELLO1, JoinType.INNER);

			criteriaQuery.select(join_AzioneLivello1_AzioneLivello2.get(AzioneLivello1Field.FIELD_AZIONE));
			criteriaQuery.where(
				criteriaBuilder.equal(root_AzioneLivello2.get(AzioneLivello2Field.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnte),
				criteriaBuilder.equal(join_AzioneLivello1_AzioneLivello2.get(AzioneLivello1Field.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(join_AzioneLivello1_AzioneLivello2.get(AzioneLivello1Field.FIELD_AZIONE).get(AzioneField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Azione> getAzioni(String keyTipologiaEnte, String keyCategoria, String keyAzione) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Azione> criteriaQuery = criteriaBuilder.createQuery(Azione.class);

			Subquery<String> subQuery_AzioneRel = criteriaQuery.subquery(String.class);
			Root<AzioneRel> root_AzioneRel = subQuery_AzioneRel.from(AzioneRel.class);

			subQuery_AzioneRel.select(root_AzioneRel.get(AzioneRelField.FIELD_AZIONE_LIVELLO2).get(AzioneField.FIELD_KEY));
			subQuery_AzioneRel.where(
				criteriaBuilder.equal(root_AzioneRel.get(AzioneRelField.FIELD_AZIONE_LIVELLO1).get(AzioneField.FIELD_KEY), keyAzione)
			);

			Root<AzioneLivello2> root_AzioneLivello2 = criteriaQuery.from(AzioneLivello2.class);
			Join<AzioneLivello1, AzioneLivello2> join_AzioneLivello1_AzioneLivello2 = root_AzioneLivello2.join(AzioneLivello2Field.FIELD_AZIONE_LIVELLO1, JoinType.INNER);

			criteriaQuery.select(join_AzioneLivello1_AzioneLivello2.get(AzioneLivello1Field.FIELD_AZIONE));
			criteriaQuery.where(
				criteriaBuilder.equal(root_AzioneLivello2.get(AzioneLivello2Field.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_KEY), keyTipologiaEnte),
				criteriaBuilder.equal(join_AzioneLivello1_AzioneLivello2.get(AzioneLivello1Field.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria),
				join_AzioneLivello1_AzioneLivello2.get(AzioneLivello1Field.FIELD_AZIONE).get(AzioneField.FIELD_KEY).in(subQuery_AzioneRel)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(join_AzioneLivello1_AzioneLivello2.get(AzioneLivello1Field.FIELD_AZIONE).get(AzioneField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}