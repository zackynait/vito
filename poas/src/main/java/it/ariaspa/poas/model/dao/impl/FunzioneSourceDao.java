package it.ariaspa.poas.model.dao.impl;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.model.dao.IFunzioneSourceDao;
import it.ariaspa.poas.model.entities.Categoria;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;
import it.ariaspa.poas.model.entities.FunzioneSource;
import it.ariaspa.poas.model.entities.FunzioneSourceRel;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.ConfigField;
import it.ariaspa.poas.model.generals.fields.DipartimentoGestionaleField;
import it.ariaspa.poas.model.generals.fields.DipartimentoGestionaleSourceField;
import it.ariaspa.poas.model.generals.fields.DipartimentoGestionaleSourcePKField;
import it.ariaspa.poas.model.generals.fields.FunzioneSourceField;
import it.ariaspa.poas.model.generals.fields.FunzioneSourcePKField;
import it.ariaspa.poas.model.generals.fields.FunzioneSourceRelField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;

@Repository
public class FunzioneSourceDao extends GenericDao implements IFunzioneSourceDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<FunzioneSource> getFunzioni(String codiceCategoria, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<FunzioneSource> criteriaQuery = criteriaBuilder.createQuery(FunzioneSource.class);

			Subquery<String> subQuery_FunzioneSourceRel = criteriaQuery.subquery(String.class);
			Root<FunzioneSourceRel> root_FunzioneSourceRel = subQuery_FunzioneSourceRel.from(FunzioneSourceRel.class);

			subQuery_FunzioneSourceRel.select(root_FunzioneSourceRel.get(FunzioneSourceRelField.FIELD_FUNZIONE_SOURCE).get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_CODICE));
			subQuery_FunzioneSourceRel.where(
				criteriaBuilder.equal(root_FunzioneSourceRel.get(FunzioneSourceRelField.FIELD_CATEGORIA).get(CategoriaField.FIELD_CODICE), codiceCategoria),
				criteriaBuilder.equal(root_FunzioneSourceRel.get(FunzioneSourceRelField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte)
			);

			Root<FunzioneSource> root_FunzioneSource = criteriaQuery.from(FunzioneSource.class);
			criteriaQuery.where(
				root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_CODICE).in(subQuery_FunzioneSourceRel),
				criteriaBuilder.between(criteriaBuilder.literal(new Date(dataInserimento.getTime())), root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_DATA_INIZIO_VALIDITA), root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_DATA_FINE_VALIDITA))
			);
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public Set<FunzioneSource> getFunzioni(String keyPianoOrganizzativo, String codiceCategoria, String codiceTipologiaEnte, String codiceStaffSource, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();

			CriteriaQuery<String> criteriaQuery_Config = criteriaBuilder.createQuery(String.class);
			Root<Config> root_Config = criteriaQuery_Config.from(Config.class);

			Subquery<String> subQuery_Categoria = criteriaQuery_Config.subquery(String.class);
			Root<Categoria> root_Categoria = subQuery_Categoria.from(Categoria.class);

			subQuery_Categoria.select(root_Categoria.get(CategoriaField.FIELD_KEY));
			subQuery_Categoria.where(
				criteriaBuilder.equal(root_Categoria.get(CategoriaField.FIELD_CODICE), codiceCategoria)
			);

			criteriaQuery_Config.select(root_Config.get(ConfigField.FIELD_CODICE));
			criteriaQuery_Config.where(
				criteriaBuilder.equal(root_Config.get(ConfigField.FIELD_CODICE_RIFERIMENTO), subQuery_Categoria)
			);

			String codiceCategoriaTrascodificato = session.createQuery(criteriaQuery_Config).getSingleResult();

			CriteriaQuery<FunzioneSource> criteriaQuery_FunzioneSource = criteriaBuilder.createQuery(FunzioneSource.class);
			Subquery<String> subQuery_FunzioneSourceRel = criteriaQuery_FunzioneSource.subquery(String.class);
			Root<FunzioneSourceRel> root_FunzioneSourceRel = subQuery_FunzioneSourceRel.from(FunzioneSourceRel.class);

			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_FunzioneSourceRel.get(FunzioneSourceRelField.FIELD_CATEGORIA).get(CategoriaField.FIELD_CODICE), codiceCategoria));
			predicates.add(criteriaBuilder.equal(root_FunzioneSourceRel.get(FunzioneSourceRelField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte));
			if (StringUtils.isNotEmpty(codiceCategoriaTrascodificato) && StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_FUNZIONI_DIPARTIMENTALE)) {
				CriteriaQuery<String> criteriaQuery_DipartimentoGestionale = criteriaBuilder.createQuery(String.class);

				Root<DipartimentoGestionale> root_DipartimentoGestionale = criteriaQuery_DipartimentoGestionale.from(DipartimentoGestionale.class);
				criteriaQuery_DipartimentoGestionale.select(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE).get(DipartimentoGestionaleSourceField.FIELD_DIPARTIMENTO_GESTIONALE_SOURCE_PK).get(DipartimentoGestionaleSourcePKField.FIELD_CODICE));
				criteriaQuery_DipartimentoGestionale.where(
					criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo),
					criteriaBuilder.equal(root_DipartimentoGestionale.get(DipartimentoGestionaleField.FIELD_CODICE), codiceStaffSource)
				);

				String codiceDipartimentoGestionaleSource = session.createQuery(criteriaQuery_DipartimentoGestionale).getSingleResult();
				predicates.add(criteriaBuilder.equal(root_FunzioneSourceRel.get(FunzioneSourceRelField.FIELD_CODICE_DIPARTIMENTO), codiceDipartimentoGestionaleSource));
			}

			subQuery_FunzioneSourceRel.select(root_FunzioneSourceRel.get(FunzioneSourceRelField.FIELD_FUNZIONE_SOURCE).get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_CODICE));
			subQuery_FunzioneSourceRel.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));

			Root<FunzioneSource> root_FunzioneSource = criteriaQuery_FunzioneSource.from(FunzioneSource.class);
			criteriaQuery_FunzioneSource.where(
				criteriaBuilder.or(criteriaBuilder.equal(root_FunzioneSource.get(FunzioneSourceField.FIELD_FLAG_DEFAULT), GenericConstants.FLAG_Y), root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_CODICE).in(subQuery_FunzioneSourceRel)),
				criteriaBuilder.between(criteriaBuilder.literal(new Date(dataInserimento.getTime())), root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_DATA_INIZIO_VALIDITA), root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_DATA_FINE_VALIDITA))
			);
			criteriaQuery_FunzioneSource.orderBy(
				criteriaBuilder.asc(root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery_FunzioneSource).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public FunzioneSource getFunzioneByNaturalId(String codiceFunzioneSource, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<FunzioneSource> criteriaQuery = criteriaBuilder.createQuery(FunzioneSource.class);

			Root<FunzioneSource> root_FunzioneSource = criteriaQuery.from(FunzioneSource.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_CODICE), codiceFunzioneSource),
				criteriaBuilder.between(criteriaBuilder.literal(new Date(dataInserimento.getTime())), root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_DATA_INIZIO_VALIDITA), root_FunzioneSource.get(FunzioneSourceField.FIELD_FUNZIONE_SOURCE_PK).get(FunzioneSourcePKField.FIELD_DATA_FINE_VALIDITA))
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