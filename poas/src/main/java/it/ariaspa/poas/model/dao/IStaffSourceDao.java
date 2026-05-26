package it.ariaspa.poas.model.dao;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.StaffSource;

public interface IStaffSourceDao {
	public Set<StaffSource> getStaffs(String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, DaoException;
	public StaffSource getStaff(String codice, String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, DaoException;
}