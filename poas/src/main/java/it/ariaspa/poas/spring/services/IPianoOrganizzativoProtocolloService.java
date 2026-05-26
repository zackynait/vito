package it.ariaspa.poas.spring.services;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoProtocolloDto;

public interface IPianoOrganizzativoProtocolloService {
	public Long getProtocolliByKeyPianoOrgnanizzativoCount(String keyPianoOrgnanizzativo) throws ApplicationException, ServiceException, DaoException;
	public void insert(PianoOrganizzativoProtocolloDto pianoOrganizzativoProtocolloDto) throws ApplicationException, ServiceException, DaoException;
}