package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Funzione;

public interface IFunzioneDao {
	public Long getFunzioniCountByFiltri(String codiceStaffSourceFilter, String codiceFilter, String descrizioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public Set<Funzione> getFunzioniByFiltri(String codiceStaffSourceFilter, String codiceFilter, String descrizioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, DaoException;
	public Set<Funzione> getFunzioniByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public Funzione getFunzioneByKey(String key) throws ApplicationException, DaoException;
	public Funzione getFunzionePreviousByNaturalId(String keyPianoOrganizzativo, String codiceFunzione) throws ApplicationException, DaoException;
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceFunzione) throws ApplicationException, DaoException;
	public void changeDataApprovazione(String keyPianoOrganizzativo, String dataApprovazione) throws ApplicationException, DaoException;
	public void insert(Funzione funzione) throws ApplicationException, DaoException;
	public void modify(Funzione funzione) throws ApplicationException, DaoException;
	public void delete(Funzione funzione) throws ApplicationException, DaoException;
	public void deleteByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
}