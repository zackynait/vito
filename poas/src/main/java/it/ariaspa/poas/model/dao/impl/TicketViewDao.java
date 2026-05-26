package it.ariaspa.poas.model.dao.impl;

import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaDelete;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.dao.ITicketViewDao;
import it.ariaspa.poas.model.entities.TicketView;
import it.ariaspa.poas.model.generals.fields.TicketViewField;
import it.ariaspa.poas.model.generals.fields.TicketViewPKField;

@Repository
public class TicketViewDao extends GenericDao implements ITicketViewDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<TicketView> getTicketByCodiceIdentificativo(String codiceIdentificativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<TicketView> criteriaQuery = criteriaBuilder.createQuery(TicketView.class);

			Root<TicketView> root_TicketView = criteriaQuery.from(TicketView.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_TicketView.get(TicketViewField.FIELD_TICKET_VIEW_PK).get(TicketViewPKField.FIELD_CODICE_IDENTIFICATIVO), codiceIdentificativo)
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public int deleteByCodiceIdentificativo(String codiceIdentificativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaDelete<TicketView> criteriaDelete = criteriaBuilder.createCriteriaDelete(TicketView.class);

			Root<TicketView> root_TicketView = criteriaDelete.from(TicketView.class);
			criteriaDelete.where(
				criteriaBuilder.equal(root_TicketView.get(TicketViewField.FIELD_TICKET_VIEW_PK).get(TicketViewPKField.FIELD_CODICE_IDENTIFICATIVO), codiceIdentificativo)
			);

			return session.createQuery(criteriaDelete).executeUpdate();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}