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
import it.ariaspa.poas.model.dao.IProcessoPianoOrganizzativoDao;
import it.ariaspa.poas.model.entities.ProcessoPianoOrganizzativo;
import it.ariaspa.poas.model.generals.fields.EnteField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.ProcessoPianoOrganizzativoField;

@Repository
public class ProcessoPianoOrganizzativoDao extends GenericDao implements IProcessoPianoOrganizzativoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<ProcessoPianoOrganizzativo> getDati(String codiceProcesso) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<ProcessoPianoOrganizzativo> criteriaQuery = criteriaBuilder.createQuery(ProcessoPianoOrganizzativo.class);

			Root<ProcessoPianoOrganizzativo> root_ProcessoPianoOrganizzativo = criteriaQuery.from(ProcessoPianoOrganizzativo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_ProcessoPianoOrganizzativo.get(ProcessoPianoOrganizzativoField.FIELD_CODICE_PROCESSO), codiceProcesso)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_ProcessoPianoOrganizzativo.get(PianoOrganizzativoField.FIELD_ENTE).get(EnteField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}