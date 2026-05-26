package it.ariaspa.poas.model.dao.impl;

import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.Tuple;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.model.dao.IPianoOrganizzativoDocumentoDao;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.Documento;
import it.ariaspa.poas.model.entities.PianoOrganizzativoDocumento;
import it.ariaspa.poas.model.entities.PianoOrganizzativoDocumentoPK;
import it.ariaspa.poas.model.generals.fields.ConfigField;
import it.ariaspa.poas.model.generals.fields.DocumentoField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoDocumentoField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoDocumentoPKField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.StatoDocumentoField;
import it.ariaspa.poas.model.generals.fields.TipologiaCaricamentoField;
import it.ariaspa.poas.model.generals.fields.TipologiaDocumentoField;
import it.ariaspa.poas.model.generals.procedures.PianoOrganizzativoDocumentoProcedure;

@Repository
public class PianoOrganizzativoDocumentoDao extends GenericDao implements IPianoOrganizzativoDocumentoDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getPianoOrganizzativoDocumentiAssentiCount(String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<PianoOrganizzativoDocumento> root_PianoOrganizzativoDocumento = criteriaQuery.from(PianoOrganizzativoDocumento.class);
			criteriaQuery.select(criteriaBuilder.count(root_PianoOrganizzativoDocumento));
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_DOCUMENTO).get(DocumentoField.FIELD_FLAG_OBBLIGATORIO), GenericConstants.FLAG_Y),
				criteriaBuilder.isNull(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_UUID_PROCESSO))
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
	public Tuple getCoerenzaDocumentiGenerati(String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Tuple> criteriaQuery = criteriaBuilder.createQuery(Tuple.class);
			
			Subquery<String> subQuery_ConfigTipologiaCaricamento = criteriaQuery.subquery(String.class);
			Root<Config> root_ConfigTipologiaCaricamento = subQuery_ConfigTipologiaCaricamento.from(Config.class);

			subQuery_ConfigTipologiaCaricamento.select(root_ConfigTipologiaCaricamento.get(ConfigField.FIELD_CODICE_RIFERIMENTO));
			subQuery_ConfigTipologiaCaricamento.where(
				criteriaBuilder.equal(root_ConfigTipologiaCaricamento.get(ConfigField.FIELD_CODICE), ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_GEN)
			);
			
			Root<PianoOrganizzativoDocumento> root_PianoOrganizzativoDocumento = criteriaQuery.from(PianoOrganizzativoDocumento.class);
	        Join<PianoOrganizzativoDocumento, PianoOrganizzativoDocumentoPK> join_PianoOrganizzativoDocumentoPK = root_PianoOrganizzativoDocumento.join(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK);
			Join<PianoOrganizzativoDocumentoPK, Documento> join_Documento = join_PianoOrganizzativoDocumentoPK.join(PianoOrganizzativoDocumentoPKField.FIELD_DOCUMENTO, JoinType.INNER);

			criteriaQuery.select(
				criteriaBuilder.tuple(
					criteriaBuilder.min(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_DATA_PROCESSO)), 
					criteriaBuilder.function(PianoOrganizzativoDocumentoProcedure.FUNCTION_DATA_ULTIMA_MODIFICA, Date.class, criteriaBuilder.literal(keyPianoOrganizzativo))
				)
			);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(join_Documento.get(DocumentoField.FIELD_TIPOLOGIA_CARICAMENTO).get(TipologiaDocumentoField.FIELD_KEY), subQuery_ConfigTipologiaCaricamento)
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
	public PianoOrganizzativoDocumento getPianoOrganizzativoDocumentoByKey(String key) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PianoOrganizzativoDocumento> criteriaQuery = criteriaBuilder.createQuery(PianoOrganizzativoDocumento.class);

			Root<PianoOrganizzativoDocumento> root_PianoOrganizzativoDocumento = criteriaQuery.from(PianoOrganizzativoDocumento.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_KEY), key)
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
	public Set<PianoOrganizzativoDocumento> getPianoOrganizzativoDocumentiPending() throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();
			
			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PianoOrganizzativoDocumento> criteriaQuery = criteriaBuilder.createQuery(PianoOrganizzativoDocumento.class);

			Subquery<String> subQuery_ConfigStatoDocumento = criteriaQuery.subquery(String.class);
			Root<Config> root_ConfigStatoDocumento = subQuery_ConfigStatoDocumento.from(Config.class);

			subQuery_ConfigStatoDocumento.select(root_ConfigStatoDocumento.get(ConfigField.FIELD_CODICE_RIFERIMENTO));
			subQuery_ConfigStatoDocumento.where(
				criteriaBuilder.equal(root_ConfigStatoDocumento.get(ConfigField.FIELD_CODICE), ConfigConstants.CONFIG_CODICE_STATO_DOCUMENTO_IN_ESECUZIONE)
			);
			
			Subquery<String> subQuery_ConfigTipologiaCaricamento = criteriaQuery.subquery(String.class);
			Root<Config> root_ConfigTipologiaCaricamento = subQuery_ConfigTipologiaCaricamento.from(Config.class);

			subQuery_ConfigTipologiaCaricamento.select(root_ConfigTipologiaCaricamento.get(ConfigField.FIELD_CODICE_RIFERIMENTO));
			subQuery_ConfigTipologiaCaricamento.where(
				criteriaBuilder.equal(root_ConfigTipologiaCaricamento.get(ConfigField.FIELD_CODICE), ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_GEN)
			);
			
			Root<PianoOrganizzativoDocumento> root_PianoOrganizzativoDocumento = criteriaQuery.from(PianoOrganizzativoDocumento.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_STATO_DOCUMENTO).get(StatoDocumentoField.FIELD_KEY), subQuery_ConfigStatoDocumento),
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_DOCUMENTO).get(DocumentoField.FIELD_TIPOLOGIA_CARICAMENTO).get(TipologiaCaricamentoField.FIELD_KEY), subQuery_ConfigTipologiaCaricamento)
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<PianoOrganizzativoDocumento> getPianoOrganizzativoDocumenti(String keyPianoOrganizzativo, String keyTipologiaDocumento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PianoOrganizzativoDocumento> criteriaQuery = criteriaBuilder.createQuery(PianoOrganizzativoDocumento.class);

			Root<PianoOrganizzativoDocumento> root_PianoOrganizzativoDocumento = criteriaQuery.from(PianoOrganizzativoDocumento.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_DOCUMENTO).get(DocumentoField.FIELD_TIPOLOGIA_DOCUMENTO).get(TipologiaDocumentoField.FIELD_KEY), keyTipologiaDocumento)
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_DOCUMENTO).get(DocumentoField.FIELD_ORDINE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<PianoOrganizzativoDocumento> getPianoOrganizzativoDocumentiDaProtocollare(String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<PianoOrganizzativoDocumento> criteriaQuery = criteriaBuilder.createQuery(PianoOrganizzativoDocumento.class);

			Root<PianoOrganizzativoDocumento> root_PianoOrganizzativoDocumento = criteriaQuery.from(PianoOrganizzativoDocumento.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
				criteriaBuilder.equal(root_PianoOrganizzativoDocumento.get(PianoOrganizzativoDocumentoField.FIELD_PIANO_ORGANIZZATIVO_DOCUMENTO_PK).get(PianoOrganizzativoDocumentoPKField.FIELD_DOCUMENTO).get(DocumentoField.FIELD_FLAG_INVIO), GenericConstants.FLAG_Y)
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public void modify(PianoOrganizzativoDocumento pianoOrganizzativoDocumento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			session.saveOrUpdate(pianoOrganizzativoDocumento);
			session.flush();
			session.clear();
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}