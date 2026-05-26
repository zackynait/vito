package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.EnteDto;

public interface IEnteService {
	public Set<EnteDto> getEnti() throws ApplicationException, ServiceException, DaoException;
	public Set<EnteDto> getEntiValidiByCriteria(Integer periodoDa, Integer periodoA) throws ApplicationException, ServiceException, DaoException;
	public Set<EnteDto> getEntiValidiByCriteria(String keyTempo) throws ApplicationException, ServiceException, DaoException;
	public Set<EnteDto> getEntiAssociatiByCriteria(String keyDirezione, String flagReale) throws ApplicationException, ServiceException, DaoException;
	public Set<EnteDto> getEntiByCriteria(String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException;
	public Set<EnteDto> getEntiByCriteria(String keyStatoIniziale, String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException;
	public Set<EnteDto> getRilevazioniEntiByCriteria(String keyTempo, String keyRilevazione, String keyTipologiaEnte) throws ApplicationException, ServiceException, DaoException;
	public EnteDto getEnteByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public EnteDto getEnteValidoByCodice(String codiceEnte) throws ApplicationException, ServiceException, DaoException;
}