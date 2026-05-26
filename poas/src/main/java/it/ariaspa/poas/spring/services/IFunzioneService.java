package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.FunzioneDto;

public interface IFunzioneService {
	public Long getFunzioniCountByFiltri(String codiceStaffSourceFilter, String codiceFilter, String descrizioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public Set<FunzioneDto> getFunzioniByFiltri(String codiceStaffSourceFilter, String codiceFilter, String descrizioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public Set<FunzioneDto> getFunzioniByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public FunzioneDto getFunzioneByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public FunzioneDto getFunzionePreviousByNaturalId(String keyPianoOrganizzativo, String codiceFunzione) throws ApplicationException, ServiceException, DaoException;
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceFunzione) throws ApplicationException, ServiceException, DaoException;
	public void undo(FunzioneDto funzioneDto) throws ApplicationException, ServiceException, DaoException;
	public void insert(FunzioneDto funzioneDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(FunzioneDto funzioneDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(FunzioneDto funzioneDto) throws ApplicationException, ServiceException, DaoException;
}