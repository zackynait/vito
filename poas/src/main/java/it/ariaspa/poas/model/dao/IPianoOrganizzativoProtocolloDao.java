package it.ariaspa.poas.model.dao;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.PianoOrganizzativoProtocollo;

public interface IPianoOrganizzativoProtocolloDao {
	public Long getProtocolliByKeyPianoOrgnanizzativoCount(String keyPianoOrgnanizzativo) throws ApplicationException, DaoException;
	public void insert(PianoOrganizzativoProtocollo pianoOrganizzativoProtocollo) throws ApplicationException, DaoException;
}