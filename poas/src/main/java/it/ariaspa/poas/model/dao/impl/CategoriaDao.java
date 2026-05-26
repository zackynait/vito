package it.ariaspa.poas.model.dao.impl;

import javax.persistence.NoResultException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.dao.ICategoriaDao;
import it.ariaspa.poas.model.entities.Categoria;
import it.ariaspa.poas.model.generals.fields.CategoriaField;

@Repository
public class CategoriaDao extends GenericDao implements ICategoriaDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Categoria getCategoriaByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Categoria> criteriaQuery = criteriaBuilder.createQuery(Categoria.class);

			Root<Categoria> root_Categoria = criteriaQuery.from(Categoria.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_Categoria.get(CategoriaField.FIELD_KEY), key)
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
}