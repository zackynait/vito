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
import it.ariaspa.poas.model.dao.IPianoOrganizzativoProtocolloDao;
import it.ariaspa.poas.model.entities.PianoOrganizzativoProtocollo;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoProtocolloField;

@Repository
public class PianoOrganizzativoProtocolloDao extends GenericDao implements IPianoOrganizzativoProtocolloDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getProtocolliByKeyPianoOrgnanizzativoCount(String keyPianoOrgnanizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
		
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<PianoOrganizzativoProtocollo> root_PianoOrganizzativoProtocollo = criteriaQuery.from(PianoOrganizzativoProtocollo.class);
			criteriaQuery.select(criteriaBuilder.count(root_PianoOrganizzativoProtocollo));
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativoProtocollo.get(PianoOrganizzativoProtocolloField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrgnanizzativo)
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
	
	@Override
	public void insert(PianoOrganizzativoProtocollo pianoOrganizzativoProtocollo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			session.flush();
			session.clear();

			session.save(pianoOrganizzativoProtocollo);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}