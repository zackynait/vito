package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;

public interface IDipartimentoGestionaleDao {
	public Long getDipartimentiGestionaliCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public Set<DipartimentoGestionale> getDipartimentiGestionaliByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, DaoException;
	public Set<DipartimentoGestionale> getDipartimentiGestionaliByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public DipartimentoGestionale getDipartimentoGestionaleByKey(String key) throws ApplicationException, DaoException;
	public DipartimentoGestionale getDipartimentoGestionaleByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException;
	public DipartimentoGestionale getDipartimentoGestionalePreviousByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException;
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException;
	public void changeDataApprovazione(String keyPianoOrganizzativo, String dataApprovazione) throws ApplicationException, DaoException;
	public void insert(DipartimentoGestionale dipartimentoGestionale) throws ApplicationException, DaoException;
	public void modify(DipartimentoGestionale dipartimentoGestionale) throws ApplicationException, DaoException;
	public void delete(DipartimentoGestionale dipartimentoGestionale) throws ApplicationException, DaoException;
	public void deleteByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
}