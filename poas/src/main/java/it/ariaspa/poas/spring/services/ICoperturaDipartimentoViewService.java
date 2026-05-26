package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.CoperturaDipartimentoViewDto;

public interface ICoperturaDipartimentoViewService {
	public Long getCopertureCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura) throws ApplicationException, ServiceException, DaoException;
	public Set<CoperturaDipartimentoViewDto> getCopertureByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyTipologiaCoperturaFilter, String flagTipologiaCoperturaFilter, String keyCopertura, Long currentPage) throws ApplicationException, ServiceException, DaoException;
}