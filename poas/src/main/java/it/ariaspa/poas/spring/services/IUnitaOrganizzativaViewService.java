package it.ariaspa.poas.spring.services;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaViewDto;

public interface IUnitaOrganizzativaViewService {
	public Long getUnitaOrganizzativeCountByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public Set<UnitaOrganizzativaViewDto> getUnitaOrganizzativeByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException;
}