package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoViewDto;

public interface IPianoOrganizzativoViewService {
	public Long getPianiOrganizzativiByFiltriCount(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter) throws ApplicationException, ServiceException, DaoException;
	public Set<PianoOrganizzativoViewDto> getPianiOrganizzativiByFiltri(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public Set<PianoOrganizzativoViewDto> getPianiOrganizzativiByFiltri(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter) throws ApplicationException, ServiceException, DaoException;
}