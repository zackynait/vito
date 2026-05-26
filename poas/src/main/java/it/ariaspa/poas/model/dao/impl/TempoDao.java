package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.Tuple;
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
import it.ariaspa.poas.model.dao.ITempoDao;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;
import it.ariaspa.poas.model.entities.Tempo;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.TempoField;

@Repository
public class TempoDao extends GenericDao implements ITempoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<Tempo> getTempi() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Tempo> criteriaQuery = criteriaBuilder.createQuery(Tempo.class);

			Root<Tempo> root_Tempo = criteriaQuery.from(Tempo.class);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_Tempo.get(TempoField.FIELD_DESCRIZIONE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Tempo> getTempiPianiOrganizzativi() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Tempo> criteriaQuery = criteriaBuilder.createQuery(Tempo.class);

			Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaQuery.from(PianoOrganizzativo.class);
			criteriaQuery.select(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO)).distinct(true);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_PERIODO_DA))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<Tuple> getTempiByValiditaPianiOrganizzativi() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Tuple> criteriaQuery = criteriaBuilder.createQuery(Tuple.class);

			Root<PianoOrganizzativo> root_PianoOrganizzativo = criteriaQuery.from(PianoOrganizzativo.class);
			criteriaQuery.multiselect(
				root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_KEY),
				root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_PERIODO_DA),
				root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_PERIODO_A),
				criteriaBuilder.function("YEAR", Integer.class, root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_DATA_INIZIO_VALIDITA)),
				criteriaBuilder.function("YEAR", Integer.class, root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_DATA_FINE_VALIDITA))
			).distinct(true);
			criteriaQuery.orderBy(
				criteriaBuilder.desc(root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_TEMPO).get(TempoField.FIELD_PERIODO_DA)),
				criteriaBuilder.desc(criteriaBuilder.function("YEAR", Integer.class, root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_DATA_INIZIO_VALIDITA))),
				criteriaBuilder.desc(criteriaBuilder.function("YEAR", Integer.class, root_PianoOrganizzativo.get(PianoOrganizzativoField.FIELD_DATA_FINE_VALIDITA)))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Tempo getTempoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			return session.load(Tempo.class, key);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}