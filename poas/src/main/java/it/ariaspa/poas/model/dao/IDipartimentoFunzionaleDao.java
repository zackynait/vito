package it.ariaspa.poas.model.dao;

import java.util.Collection;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.DipartimentoFunzionale;

public interface IDipartimentoFunzionaleDao {
	public Long getDipartimentiFunzionaliCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public Long getDipartimentoFunzionaleByNaturalIdCount(String keyPianoOrganizzativo, String codice) throws ApplicationException, DaoException;
	public Collection<DipartimentoFunzionale> getDipartimentiFunzionaliByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, DaoException;
	public DipartimentoFunzionale getDipartimentoFunzionaleByKey(String key) throws ApplicationException, DaoException;
	public DipartimentoFunzionale getDipartimentoFunzionaleByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException;
	public DipartimentoFunzionale getDipartimentoFunzionalePreviousByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, DaoException;
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceDipartimento, String keyCategoria) throws ApplicationException, DaoException;
	public void changeDataApprovazione(String keyPianoOrganizzativo, String dataApprovazione) throws ApplicationException, DaoException;
	public void insert(DipartimentoFunzionale dipartimentoFunzionale) throws ApplicationException, DaoException;
	public void modify(DipartimentoFunzionale dipartimentoFunzionale) throws ApplicationException, DaoException;
	public void delete(DipartimentoFunzionale dipartimentoFunzionale) throws ApplicationException, DaoException;
	public void deleteByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
}