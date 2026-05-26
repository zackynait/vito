package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.Contatto;

public interface IContattoDao {
	public Long getContattiPresentiCount(String keyEnte, String codiceTipologiaContattoTrascodificato) throws ApplicationException, DaoException;
	public Long getContattiByFiltriCount(String keyEnteFilter, String nomeFilter, String cognomeFilter) throws ApplicationException, DaoException;
	public Long getContattiByFiltriCount(String keyEnteFilter, String nomeFilter, String cognomeFilter, String keyTipologiaContatto) throws ApplicationException, DaoException;
	public Set<Contatto> getContattiByFiltri(String keyEnteFilter, String nomeFilter, String cognomeFilter, Long currentPage) throws ApplicationException, DaoException;
	public Set<Contatto> getContattiByFiltri(String keyEnteFilter, String nomeFilter, String cognomeFilter, String keyTipologiaContatto, Long currentPage) throws ApplicationException, DaoException;
	public Contatto getContattoByKey(String key) throws ApplicationException, DaoException;
	public void insert(Contatto contatto) throws ApplicationException, DaoException;
	public void modify(Contatto contatto) throws ApplicationException, DaoException;
	public void delete(Contatto contatto) throws ApplicationException, DaoException;
}