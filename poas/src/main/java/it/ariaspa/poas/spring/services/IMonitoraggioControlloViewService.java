package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.MonitoraggioControlloViewDto;

public interface IMonitoraggioControlloViewService {
	public Long getMonitoraggioControlliCount(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public MonitoraggioControlloViewDto getUltimoMonitoraggioControllo(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public Set<MonitoraggioControlloViewDto> getMonitoraggioControlli(String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException;
}