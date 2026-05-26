package it.ariaspa.poas.model.dao;

import java.util.Set;

import javax.persistence.Tuple;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Tempo;

public interface ITempoDao {
	public Set<Tempo> getTempi() throws ApplicationException, DaoException;
	public Set<Tempo> getTempiPianiOrganizzativi() throws ApplicationException, DaoException;
	public Set<Tuple> getTempiByValiditaPianiOrganizzativi() throws ApplicationException, DaoException;
	public Tempo getTempoByKey(String key) throws ApplicationException, DaoException;
}