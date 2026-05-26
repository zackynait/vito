package it.ariaspa.poas.model.dao.impl;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.NoResultException;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.commons.lang.exception.ExceptionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.model.dao.ICoperturaUnitaOrganizzativaViewDao;
import it.ariaspa.poas.model.entities.CoperturaUnitaOrganizzativaView;
import it.ariaspa.poas.model.generals.fields.CoperturaUnitaOrganizzativaViewField;
import it.ariaspa.poas.model.generals.fields.RilevazionePianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.TipologiaCoperturaField;
import it.ariaspa.poas.model.generals.fields.TipologiaStrutturaField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaViewField;

@Repository
public class CoperturaUnitaOrganizzativaViewDao extends GenericDao implements ICoperturaUnitaOrganizzativaViewDao {
	private Logger logger = LogManager.getLogger(getClass().getName());

	@Override
	public Long getCopertureCountByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);

			Root<CoperturaUnitaOrganizzativaView> root_CoperturaUnitaOrganizzativaView = criteriaQuery.from(CoperturaUnitaOrganizzativaView.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(codiceDipartimentoGestionaleFilter))
				predicates.add(criteriaBuilder.like(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceDipartimentoGestionaleFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(codiceFilter))
				predicates.add(criteriaBuilder.like(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyTipologiaStrutturaFilter))
				predicates.add(criteriaBuilder.equal(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_KEY), keyTipologiaStrutturaFilter));
			if (StringUtils.isNotEmpty(keyTipologiaCoperturaFilter))
				predicates.add(criteriaBuilder.equal(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_TIPOLOGIA_COPERTURA).get(TipologiaCoperturaField.FIELD_KEY), keyTipologiaCoperturaFilter));
			if (StringUtils.isNotEmpty(flagTipologiaCoperturaFilter) && StringUtils.equals(flagTipologiaCoperturaFilter, GenericConstants.FLAG_Y))
				predicates.add(criteriaBuilder.isNull(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_TIPOLOGIA_COPERTURA)));
			predicates.add(criteriaBuilder.equal(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_RILEVAZIONE_PIANO_ORGANIZZATIVO).get(RilevazionePianoOrganizzativoField.FIELD_KEY), keyCopertura));

			criteriaQuery.select(criteriaBuilder.count(root_CoperturaUnitaOrganizzativaView));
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
	public Set<CoperturaUnitaOrganizzativaView> getCopertureByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura, Long currentPage) throws ApplicationException, DaoException {
		try {
			Session session = sessionFactory.getCurrentSession();

			CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<CoperturaUnitaOrganizzativaView> criteriaQuery = criteriaBuilder.createQuery(CoperturaUnitaOrganizzativaView.class);

			Root<CoperturaUnitaOrganizzativaView> root_CoperturaUnitaOrganizzativaView = criteriaQuery.from(CoperturaUnitaOrganizzativaView.class);

			List<Predicate> predicates = new ArrayList<>();
			if (StringUtils.isNotEmpty(codiceDipartimentoGestionaleFilter))
				predicates.add(criteriaBuilder.like(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_CODICE_DIPARTIMENTO_GESTIONALE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceDipartimentoGestionaleFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(codiceFilter))
				predicates.add(criteriaBuilder.like(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_CODICE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(codiceFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(descrizioneFilter))
				predicates.add(criteriaBuilder.like(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_DESCRIZIONE), StringUtils.join(GenericConstants.FLAG_PERCENTAGE, StringUtils.upperCase(descrizioneFilter), GenericConstants.FLAG_PERCENTAGE)));
			if (StringUtils.isNotEmpty(keyTipologiaStrutturaFilter))
				predicates.add(criteriaBuilder.equal(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_TIPOLOGIA_STRUTTURA).get(TipologiaStrutturaField.FIELD_KEY), keyTipologiaStrutturaFilter));
			if (StringUtils.isNotEmpty(keyTipologiaCoperturaFilter))
				predicates.add(criteriaBuilder.equal(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_TIPOLOGIA_COPERTURA).get(TipologiaCoperturaField.FIELD_KEY), keyTipologiaCoperturaFilter));
			if (StringUtils.isNotEmpty(flagTipologiaCoperturaFilter) && StringUtils.equals(flagTipologiaCoperturaFilter, GenericConstants.FLAG_Y))
				predicates.add(criteriaBuilder.isNull(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_TIPOLOGIA_COPERTURA)));
			predicates.add(criteriaBuilder.equal(root_CoperturaUnitaOrganizzativaView.get(CoperturaUnitaOrganizzativaViewField.FIELD_RILEVAZIONE_PIANO_ORGANIZZATIVO).get(RilevazionePianoOrganizzativoField.FIELD_KEY), keyCopertura));

			criteriaQuery.where(criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()])));
			criteriaQuery.orderBy(
				criteriaBuilder.asc(root_CoperturaUnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_CATEGORIA_ORDINE)),
				criteriaBuilder.asc(root_CoperturaUnitaOrganizzativaView.get(UnitaOrganizzativaViewField.FIELD_ORDINE))
			);

			TypedQuery<CoperturaUnitaOrganizzativaView> typedQuery = session.createQuery(criteriaQuery);
			typedQuery.setFirstResult((currentPage.intValue()-1)*Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)).intValue());
			typedQuery.setMaxResults(Integer.valueOf(environment.getProperty(PropertyConstants.PROPERTY_DEFAULT_RECORDS_PAGE)));

			return new LinkedHashSet<>(typedQuery.getResultList());
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new DaoException(exception.getMessage(), exception.getCause());
		}
	}
}