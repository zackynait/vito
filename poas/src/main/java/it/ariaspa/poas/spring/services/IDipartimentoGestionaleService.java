package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleDto;

public interface IDipartimentoGestionaleService {
	public Long getDipartimentiGestionaliCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public Set<DipartimentoGestionaleDto> getDipartimentiGestionaliByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public Set<DipartimentoGestionaleDto> getDipartimentiGestionaliByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public DipartimentoGestionaleDto getDipartimentoGestionaleByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public DipartimentoGestionaleDto getDipartimentoGestionalePreviousByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, ServiceException, DaoException;
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, ServiceException, DaoException;
	public void undo(DipartimentoGestionaleDto dipartimentoGestionaleDto) throws ApplicationException, ServiceException, DaoException;
	public void insert(DipartimentoGestionaleDto dipartimentoGestionaleDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(DipartimentoGestionaleDto dipartimentoGestionaleDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(DipartimentoGestionaleDto dipartimentoGestionaleDto) throws ApplicationException, ServiceException, DaoException;
}