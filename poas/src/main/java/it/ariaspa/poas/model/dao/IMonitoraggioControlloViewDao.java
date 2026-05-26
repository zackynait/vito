package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.MonitoraggioControlloView;

public interface IMonitoraggioControlloViewDao {
	public Long getMonitoraggioControlliCount(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public MonitoraggioControlloView getUltimoMonitoraggioControllo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public Set<MonitoraggioControlloView> getMonitoraggioControlli(String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, DaoException;
}