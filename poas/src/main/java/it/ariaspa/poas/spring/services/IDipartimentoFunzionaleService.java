package it.ariaspa.poas.spring.services;

import java.util.Collection;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleDto;

public interface IDipartimentoFunzionaleService {
	public Long getDipartimentiFunzionaliCountByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public Collection<DipartimentoFunzionaleDto> getDipartimentiFunzionaliByFiltri(String codiceFilter, String descrizioneFilter, String keyDirezioneFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException;
	public DipartimentoFunzionaleDto getDipartimentoFunzionaleByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public DipartimentoFunzionaleDto getDipartimentoFunzionalePreviousByNaturalId(String keyPianoOrganizzativo, String codiceDipartimento) throws ApplicationException, ServiceException, DaoException;
	public String generateProgressivo(String keyPianoOrganizzativo, String codiceDipartimento, String keyCategoria) throws ApplicationException, ServiceException, DaoException;
	public void undo(DipartimentoFunzionaleDto dipartimentoFunzionaleDto) throws ApplicationException, ServiceException, DaoException;
	public void insert(DipartimentoFunzionaleDto dipartimentoFunzionaleDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(DipartimentoFunzionaleDto dipartimentoFunzionaleDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(DipartimentoFunzionaleDto dipartimentoFunzionaleDto) throws ApplicationException, ServiceException, DaoException;
}