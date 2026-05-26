package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.CoperturaUnitaOrganizzativaView;

public interface ICoperturaUnitaOrganizzativaViewDao {
	public Long getCopertureCountByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura) throws ApplicationException, DaoException;
	public Set<CoperturaUnitaOrganizzativaView> getCopertureByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura, Long currentPage) throws ApplicationException, DaoException;
}