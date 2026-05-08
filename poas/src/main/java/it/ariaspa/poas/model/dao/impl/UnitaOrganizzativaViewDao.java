package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaViewDao;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaView;
import it.ariaspa.poas.model.generals.fields.AzioneField;
import it.ariaspa.poas.model.generals.fields.CategoriaField;
import it.ariaspa.poas.model.generals.fields.ConfigField;
import it.ariaspa.poas.model.generals.fields.PianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.TipologiaStrutturaField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaViewField;

@Repository
public class UnitaOrganizzativaViewDao extends GenericDao implements IUnitaOrganizzativaViewDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getUnitaOrganizzativeCountByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<UnitaOrganizzativaView> root_UnitaOrganizzativaView = criteriaQuery.from(UnitaOrganizzativaView.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(codiceDipartimentoGestionaleFilter))
				predicates.add(criteriaBuilder.like(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceDipartimentoGestionaleFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(codiceFilter))
				predicates.add(criteriaBuilder.like(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyTipologiaStrutturaFilter))
				predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_KEY), keyTipologiaStrutturaFilter));
			if (StringUtils.isNotEmpty(keyAzioneFilter))
				predicates.add(criteriaBuilder.like(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_AZIONE).get(AzioneField.FIELD_KEY), keyAzioneFilter));
			if (StringUtils.isNotEmpty(dataModificaDaFilter))
				predicates.add(criteriaBuilder.greaterThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DATA_MODIFICA), root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaDaFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			if (StringUtils.isNotEmpty(dataModificaAFilter))
				predicates.add(criteriaBuilder.lessThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DATA_MODIFICA), root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaAFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria));
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));

			criteriaQuery.select(criteriaBuilder.count(root_UnitaOrganizzativaView));
			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));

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
	public Set<UnitaOrganizzativaView> getUnitaOrganizzativeByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<UnitaOrganizzativaView> criteriaQuery = criteriaBuilder.createQuery(UnitaOrganizzativaView.class);

			Root<UnitaOrganizzativaView> root_UnitaOrganizzativaView = criteriaQuery.from(UnitaOrganizzativaView.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(codiceDipartimentoGestionaleFilter))
				predicates.add(criteriaBuilder.like(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceDipartimentoGestionaleFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(codiceFilter))
				predicates.add(criteriaBuilder.like(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyTipologiaStrutturaFilter))
				predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_KEY), keyTipologiaStrutturaFilter));
			if (StringUtils.isNotEmpty(keyAzioneFilter))
				predicates.add(criteriaBuilder.like(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_AZIONE).get(AzioneField.FIELD_KEY), keyAzioneFilter));
			if (StringUtils.isNotEmpty(dataModificaDaFilter))
				predicates.add(criteriaBuilder.greaterThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DATA_MODIFICA), root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaDaFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			if (StringUtils.isNotEmpty(dataModificaAFilter))
				predicates.add(criteriaBuilder.lessThanOrEqualTo(criteriaBuilder.function("TRUNC", Date.class, criteriaBuilder.coalesce(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DATA_MODIFICA), root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_DATA_INSERIMENTO))), DateUtils.parseDate(dataModificaAFilter, GenericConstants.FORMAT_DATE_DEFAULT)));
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_CATEGORIA).get(CategoriaField.FIELD_KEY), keyCategoria));
			predicates.add(criteriaBuilder.equal(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_PIANO_ORGANIZZATIVO).get(PianoOrganizzativoField.FIELD_KEY), keyPianoOrganizzativo));

			// Filtro per POAS semplificato: esclude strutture complesse (SC) e articolazioni (ART)
			// Escludi strutture complesse e articolazioni se il POAS è semplificato
			Predicate excludeComplexStructures = criteriaBuilder.not(
				criteriaBuilder.or(
					criteriaBuilder.equal(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_CONFIG).get(ConfigField.FIELD_CODICE), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA),
					criteriaBuilder.equal(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_CONFIG).get(ConfigField.FIELD_CODICE), ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_ARTICOLAZIONI)
				)
			);

			predicates.add(excludeComplexStructures);

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_UnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_ORDINE))
			);

			TypedQuery<UnitaOrganizzativaView> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}