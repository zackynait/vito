package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.ContattoDto;

public interface IContattoService {
	public Long getContattiPresentiCount(String keyEnte, String codiceTipologiaContattoTrascodificato) throws ApplicationException, ServiceException, DaoException;
	public Long getContattiByFiltriCount(String keyEnteFilter, String nomeFilter, String cognomeFilter) throws ApplicationException, ServiceException, DaoException;
	public Long getContattiByFiltriCount(String keyEnteFilter, String nomeFilter, String cognomeFilter, String keyTipologiaContatto) throws ApplicationException, ServiceException, DaoException;
	public Set<ContattoDto> getContattiByFiltri(String keyEnteFilter, String nomeFilter, String cognomeFilter, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public Set<ContattoDto> getContattiByFiltri(String keyEnteFilter, String nomeFilter, String cognomeFilter, String keyTipologiaContatto, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public ContattoDto getContattoByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public void insert(ContattoDto contattoDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(ContattoDto contattoDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(ContattoDto contattoDto) throws ApplicationException, ServiceException, DaoException;
}