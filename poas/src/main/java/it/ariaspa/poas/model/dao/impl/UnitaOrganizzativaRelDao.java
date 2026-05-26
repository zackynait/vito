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
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaRelDao;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaRel;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaRelField;

@Repository
public class UnitaOrganizzativaRelDao extends GenericDao implements IUnitaOrganizzativaRelDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<UnitaOrganizzativaRel> getUnitaOrganizzativeLivello2ByUnitaOrganizzativaLivello1(String keyUnitaOrganizzativaLivello1) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativaRel> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativaRel.class);

			Root<UnitaOrganizzativaRel> root_UnitaOrganizzativaRel = criteriaQuery.from(UnitaOrganizzativaRel.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UnitaOrganizzativaRel.get(UnitaOrganizzativaRelField.FIELD_UNITA_ORGANIZZATIVA_LIVELLO_1).get(UnitaOrganizzativaField.FIELD_KEY), keyUnitaOrganizzativaLivello1)
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}