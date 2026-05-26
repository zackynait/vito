package it.ariaspa.poas.model.dao;

import java.util.Set;

import javax.persistence.Tuple;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.PianoOrganizzativoDocumento;

public interface IPianoOrganizzativoDocumentoDao {
	public Long getPianoOrganizzativoDocumentiAssentiCount(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public Tuple getCoerenzaDocumentiGenerati(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public PianoOrganizzativoDocumento getPianoOrganizzativoDocumentoByKey(String key) throws ApplicationException, DaoException;
	public Set<PianoOrganizzativoDocumento> getPianoOrganizzativoDocumentiPending() throws ApplicationException, DaoException;
	public Set<PianoOrganizzativoDocumento> getPianoOrganizzativoDocumenti(String keyPianoOrganizzativo, String keyTipologiaDocumento) throws ApplicationException, DaoException;
	public Set<PianoOrganizzativoDocumento> getPianoOrganizzativoDocumentiDaProtocollare(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public void modify(PianoOrganizzativoDocumento pianoOrganizzativoDocumento) throws ApplicationException, DaoException;
}