package it.ariaspa.poas.spring.services;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDocumentoDto;

public interface IPianoOrganizzativoDocumentoService {
	public Long getPianoOrganizzativoDocumentiAssentiCount(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public HashMap<String, Timestamp> getCoerenzaDocumentiGenerati(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public PianoOrganizzativoDocumentoDto getPianoOrganizzativoDocumentoByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public Set<PianoOrganizzativoDocumentoDto> getPianoOrganizzativoDocumenti(String keyPianoOrganizzativo, String keyTipologiaDocumento) throws ApplicationException, ServiceException, DaoException;
	public Set<PianoOrganizzativoDocumentoDto> getPianoOrganizzativoDocumentiDaProtocollare(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public void modify(PianoOrganizzativoDocumentoDto pianoOrganizzativoDocumentoDto) throws ApplicationException, ServiceException, DaoException;
}