package it.ariaspa.poas.spring.services;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaDto;

public interface IUnitaOrganizzativaService {
	public Set<UnitaOrganizzativaDto> getUnitaOrganizzativeByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException;
	public Set<UnitaOrganizzativaDto> getUnitaOrganizzativeAfferenti(String keyPianoOrganizzativo, String codiceDipartimentoGestionale) throws ApplicationException, ServiceException, DaoException;
	public Set<UnitaOrganizzativaDto> getUnitaOrganizzativeAfferenti(String keyPianoOrganizzativo, String codiceDipartimentoGestionale, String codiceTipologiaStruttura, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException;
	public UnitaOrganizzativaDto getUnitaOrganizzativaByKey(String key) throws ApplicationException, ServiceException, DaoException;
	public UnitaOrganizzativaDto getUnitaOrganizzativaByNaturalId(String keyPianoOrganizzativo, String codiceUnitaOrganizzativa, String codicePresidio) throws ApplicationException, ServiceException, DaoException;
	public UnitaOrganizzativaDto getUnitaOrganizzativaPreviousByNaturalId(String keyPianoOrganizzativo, String codiceUnitaOrganizzativa, String codicePresidio) throws ApplicationException, ServiceException, DaoException;
	public String generateProgressivo(String keyPianoOrganizzativo, String codicePresidio, String codiceUnitaOrganizzativa) throws ApplicationException, ServiceException, DaoException;
	public void copy(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException;
	public void undo(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException;
	public void insert(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException;
	public void modify(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException;
	public void delete(UnitaOrganizzativaDto unitaOrganizzativaDto) throws ApplicationException, ServiceException, DaoException;
}