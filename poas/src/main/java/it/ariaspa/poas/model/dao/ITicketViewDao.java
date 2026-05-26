package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.TicketView;

public interface ITicketViewDao {
	public Set<TicketView> getTicketByCodiceIdentificativo(String codiceIdentificativo) throws ApplicationException, DaoException;
	public int deleteByCodiceIdentificativo(String codiceIdentificativo) throws ApplicationException, DaoException;
}