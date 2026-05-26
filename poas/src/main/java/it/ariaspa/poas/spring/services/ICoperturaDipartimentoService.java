package it.ariaspa.poas.spring.services;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.CoperturaDipartimentoDto;

public interface ICoperturaDipartimentoService {
	public CoperturaDipartimentoDto getCoperturaDipartimentoGestionaleByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public CoperturaDipartimentoDto getCoperturaDipartimentoFunzionaleByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public void modify(CoperturaDipartimentoDto coperturaDipartimentoDto) throws ApplicationException, ServiceException, DaoException;
}