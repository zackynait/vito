package it.ariaspa.poas.model.dao.impl;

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
import it.ariaspa.poas.model.dao.IDocumentoRuoloDao;
import it.ariaspa.poas.model.entities.DocumentoRuolo;
import it.ariaspa.poas.model.generals.fields.DocumentoField;
import it.ariaspa.poas.model.generals.fields.DocumentoRuoloField;
import it.ariaspa.poas.model.generals.fields.RuoloField;

@Repository
public class DocumentoRuoloDao extends GenericDao implements IDocumentoRuoloDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public DocumentoRuolo getDocumentoRuoloByNaturalId(String keyDocumento, String keyRuolo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<DocumentoRuolo> criteriaQuery = criteriaBuilder.createQuery(DocumentoRuolo.class);

			Root<DocumentoRuolo> root_DocumentoRuolo = criteriaQuery.from(DocumentoRuolo.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_DocumentoRuolo.get(DocumentoRuoloField.FIELD_DOCUMENTO).get(DocumentoField.FIELD_KEY), keyDocumento),
				criteriaBuilder.equal(root_DocumentoRuolo.get(DocumentoRuoloField.FIELD_RUOLO).get(RuoloField.FIELD_KEY), keyRuolo)
			);

			return session.createQuery(criteriaQuery).getSingleResult();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}