package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.CoperturaDipartimentoView;

public interface ICoperturaDipartimentoViewDao {
	public Long getCopertureCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura) throws ApplicationException, DaoException;
	public Set<CoperturaDipartimentoView> getCopertureByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura, Long currentPage) throws ApplicationException, DaoException;
}