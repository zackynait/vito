package it.ariaspa.poas.model.dao;

import java.util.Set;

import com.google.common.collect.Multimap;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.PianoOrganizzativo;

public interface IPianoOrganizzativoDao {
	public Set<PianoOrganizzativo> getPianiOrganizzativiByKeyEnte(String keyEnte) throws ApplicationException, DaoException;
	public PianoOrganizzativo getPianoOrganizzativoByKey(String key) throws ApplicationException, DaoException;
	public PianoOrganizzativo getLastPianoOrganizzativoByKeyEnte(String keyEnte) throws ApplicationException, DaoException;
	public PianoOrganizzativo getLastPianoOrganizzativoByCriteria(String keyEnte, String keyStatoIniziale) throws ApplicationException, DaoException;
	public Long controlPianoOrganizzativo(String keyPianoOrganizzativo, String codiceProcesso, String username) throws ApplicationException, DaoException;
	public void changeStatusPianiOrganizzativi(String keyPianoOrganizzativo, String keyStato, String username) throws ApplicationException, DaoException;
	public void changeStatusPianiOrganizzativi(String keyPianoOrganizzativo, String keyStato, String dataApprovazione, String codiceProcessoDelibera, String numeroDelibera, String username) throws ApplicationException, DaoException;
	public Long insert(Integer scelta, Integer periodoDa, Integer periodoA, String keyTempo, String dataInizioValidita, String dataFineValidita, String dataInizioProtocollazione, String dataFineProtocollazione, String isSimplified, Multimap<String, String> mapDocumentoEnte, String codiceProcesso, String username) throws ApplicationException, DaoException;
	public void modify(PianoOrganizzativo pianoOrganizzativo) throws ApplicationException, DaoException;
	public void delete(PianoOrganizzativo pianoOrganizzativo) throws ApplicationException, DaoException;
}