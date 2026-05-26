package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;

public interface IRilevazionePianoOrganizzativoDao {
	public Long getRilevazioniCopertureEmptyByKeyCount(String key) throws ApplicationException, DaoException;
	public Long getRilevazioniPianiOrganizzativiByFiltriCount(String keyTempoFilter, String keyEnteFilter, String keyRilevazioneFilter, String keyStatoRilevazioneFilter) throws ApplicationException, DaoException;
	public Set<RilevazionePianoOrganizzativo> getRilevazioniPianiOrganizzativiByFiltri(String keyTempoFilter, String keyEnteFilter, String keyRilevazioneFilter, String keyStatoRilevazioneFilter, Long currentPage) throws ApplicationException, DaoException;
	public Set<RilevazionePianoOrganizzativo> getRilevazioniPianoOrganizzativoByKeyRilevazione(String keyRilevazione) throws ApplicationException, DaoException;
	public Set<RilevazionePianoOrganizzativo> getRilevazioniPianoOrganizzativoByKeyEnte(String keyEnte) throws ApplicationException, DaoException;
	public RilevazionePianoOrganizzativo getRilevazionePianoOrganizzativoByKey(String key) throws ApplicationException, DaoException;
	public void modify(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo) throws ApplicationException, DaoException;
	public void delete(RilevazionePianoOrganizzativo rilevazionePianoOrganizzativo) throws ApplicationException, DaoException;
}