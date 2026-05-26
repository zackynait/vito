package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.ReportControllo;

public interface IReportControlloDao {
	public Long getReportControlliNonGiustificatiCount(String keyPianoOrganizzativo, String codiceProcesso) throws ApplicationException, DaoException;
	public Long getReportControlliDaGiustificareByFilterCount(String keyPianoOrganizzativo, String codiceProcesso, String codiceFilter, String descrizioneFilter) throws ApplicationException, DaoException;
	public Set<ReportControllo> getReportControlliDaGiustificareByFilter(String keyPianoOrganizzativo, String codiceProcesso, String codiceFilter, String descrizioneFilter, Long currentPage) throws ApplicationException, DaoException;
	public Set<ReportControllo> getReportControlliByFilter(String keyPianoOrganizzativo, String codiceProcesso, String codiceControlloFilter, String descrizioneControlloFilter) throws ApplicationException, DaoException;
	public ReportControllo getReportControlloByKey(String key) throws ApplicationException, DaoException;
	public void updateGiustificazione(ReportControllo reportControllo) throws ApplicationException, DaoException;
	public void updateStatoByFilter(String keyPianoOrganizzativo, String codiceProcesso, String username) throws ApplicationException, DaoException;
	public void deleteByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
}