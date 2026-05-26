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
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaSourceDao;
import it.ariaspa.poas.model.entities.Categoria;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaSource;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.ConfigField;
import it.ariaspa.poas.model.generals.fields.TipologiaEnteField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaSourceField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaSourcePKField;

@Repository
public class UnitaOrganizzativaSourceDao extends GenericDao implements IUnitaOrganizzativaSourceDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Set<UnitaOrganizzativaSource> getUnitaOrganizzative(String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, DaoException {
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

			CriteriaQuery<UnitaOrganizzativaSource> criteriaQuery_UnitaOrganizzativaSource = criteriaBuilder.createQuery(UnitaOrganizzativaSource.class);
			Root<UnitaOrganizzativaSource> root_UnitaOrganizzativaSource = criteriaQuery_UnitaOrganizzativaSource.from(UnitaOrganizzativaSource.class);

			List<Predicate> predicates = new ArrayList<>();
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte));
			predicates.add(
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
			);
			if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIPARTIMENTALE)) {
				predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_FLAG_DISTRETTO), GenericConstants.FLAG_N));
				predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_FLAG_DISTRETTO_AFFERENZA), GenericConstants.FLAG_N));
			}

			criteriaQuery_UnitaOrganizzativaSource.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery_UnitaOrganizzativaSource.orderBy(
				criteriaBuilder.asc(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_CODICE))
			);

			return new LinkedHashSet<>(session.createQuery(criteriaQuery_UnitaOrganizzativaSource).getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}

	@Override
	public UnitaOrganizzativaSource getUnitaOrganizzativaByNaturalId(String codiceUnitaOrganizzativa, String codiceTipologiaEnte, Timestamp dataInserimento) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativaSource> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativaSource.class);

			Root<UnitaOrganizzativaSource> root_UnitaOrganizzativaSource = criteriaQuery.from(UnitaOrganizzativaSource.class);
			criteriaQuery.where(
				criteriaBuilder.equal(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_CODICE), codiceUnitaOrganizzativa),
				criteriaBuilder.equal(root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_TIPOLOGIA_ENTE).get(TipologiaEnteField.FIELD_CODICE), codiceTipologiaEnte),
				criteriaBuilder.between(
					criteriaBuilder.literal(new Date(dataInserimento.getTime())),
					root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_DATA_INIZIO_VALIDITA),
					root_UnitaOrganizzativaSource.get(UnitaOrganizzativaSourceField.FIELD_UNITA_ORGANIZZATIVA_SOURCE_PK).get(UnitaOrganizzativaSourcePKField.FIELD_DATA_FINE_VALIDITA)
				)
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