package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.ProcessoPianoOrganizzativo;

public interface IProcessoPianoOrganizzativoDao {
	public Set<ProcessoPianoOrganizzativo> getDati(String codiceProcesso) throws ApplicationException, DaoException;
}