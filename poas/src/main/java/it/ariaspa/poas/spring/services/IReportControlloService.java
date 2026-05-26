package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.ReportControlloDto;

public interface IReportControlloService {
	public Long getReportControlliNonGiustificatiCount(String keyPianoOrganizzativo, String codiceProcesso) throws ApplicationException, ServiceException, DaoException;
	public Long getReportControlliDaGiustificareByFilterCount(String keyPianoOrganizzativo, String codiceProcesso, String codiceFilter, String descrizioneFilter) throws ApplicationException, ServiceException, DaoException;
	public Set<ReportControlloDto> getReportControlliDaGiustificareByFilter(String keyPianoOrganizzativo, String codiceProcesso, String codiceFilter, String descrizioneFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public Set<ReportControlloDto> getReportControlliByFilter(String keyPianoOrganizzativo, String codiceProcesso, String codiceControlloFilter, String descrizioneControlloFilter) throws ApplicationException, ServiceException, DaoException;
	public ReportControlloDto getReportControlloByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public void updateGiustificazione(ReportControlloDto reportControlloDto) throws ApplicationException, ServiceException, DaoException;
	public void updateStatoByFilter(String keyPianoOrganizzativo, String codiceProcesso, String username) throws ApplicationException, ServiceException, DaoException;
}