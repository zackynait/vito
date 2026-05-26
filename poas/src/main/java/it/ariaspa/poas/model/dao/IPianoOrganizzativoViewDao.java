package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.PianoOrganizzativoView;

public interface IPianoOrganizzativoViewDao {
	public Long getPianiOrganizzativiByFiltriCount(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter) throws ApplicationException, DaoException;
	public Set<PianoOrganizzativoView> getPianiOrganizzativiByFiltri(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter, Long currentPage) throws ApplicationException, DaoException;
	public Set<PianoOrganizzativoView> getPianiOrganizzativiByFiltri(String keyTempoFilter, String keyVersioneFilter, String keyTipologiaEnteFilter, String keyEnteFilter, String keyStatoFilter, String keyStatoControlloFilter) throws ApplicationException, DaoException;
}