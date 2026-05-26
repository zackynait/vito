package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;

public interface IRilevazionePianoOrganizzativoService {
	public Long getRilevazioniCopertureEmptyByKeyCount(String key) throws ApplicationException, ServiceException, DaoException;
	public Long getRilevazioniPianiOrganizzativiByFiltriCount(String keyTempoFilter, String keyEnteFilter, String keyRilevazioneFilter, String keyStatoRilevazioneFilter) throws ApplicationException, ServiceException, DaoException;
	public Set<RilevazionePianoOrganizzativoDto> getRilevazioniPianiOrganizzativiByFiltri(String keyTempoFilter, String keyEnteFilter, String keyRilevazioneFilter, String keyStatoRilevazioneFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public Set<RilevazionePianoOrganizzativoDto> getRilevazioniPianoOrganizzativoByKeyEnte(String keyEnte) throws ApplicationException, ServiceException, DaoException;
	public RilevazionePianoOrganizzativoDto getRilevazionePianoOrganizzativoByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public void confirm(RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto) throws ApplicationException, ServiceException, DaoException;
}