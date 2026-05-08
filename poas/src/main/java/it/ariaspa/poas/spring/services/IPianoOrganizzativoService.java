package it.ariaspa.poas.spring.services;

import java.util.List;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.DocumentoEnteDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;

public interface IPianoOrganizzativoService {
	public Set<PianoOrganizzativoDto> getPianiOrganizzativiByKeyEnte(String keyEnte) throws ApplicationException, ServiceException, DaoException;
	public PianoOrganizzativoDto getPianoOrganizzativoByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public Long controlPianoOrganizzativo(String keyPianoOrganizzativo, String codiceProcesso, String username) throws ApplicationException, ServiceException, DaoException;
	public void changeStatusPianiOrganizzativi(String keyStatoIniziale, String keyStatoFinale, List<String> keysEnte) throws ApplicationException, ServiceException, DaoException;
	public void changeStatusPianiOrganizzativi(String keyStatoIniziale, String keyStatoFinale, List<String> keysEnte, String dataApprovazione, String numeroDelibera, String codiceProcessoDelibera) throws ApplicationException, ServiceException, DaoException;
	public Long insert(Integer scelta, Integer periodoDa, Integer periodoA, String keyTempo, String dataInizioValidita, String dataFineValidita, String dataInizioProtocollazione, String dataFineProtocollazione, String isSimplified, List<DocumentoEnteDto> documentoEnti, String codiceProcesso, String username) throws ApplicationException, ServiceException, DaoException;	
	public void modify(PianoOrganizzativoDto pianoOrganizzativoDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(PianoOrganizzativoDto pianoOrganizzativoDto) throws ApplicationException, ServiceException, DaoException;
}