package it.ariaspa.poas.model.dao;

import java.sql.Timestamp;
import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.UnitaOrganizzativa;

public interface IUnitaOrganizzativaDao {
	public Set<UnitaOrganizzativa> getUnitaOrganizzativeByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
	public Set<UnitaOrganizzativa> getUnitaOrganizzativeAfferenti(String keyPianoOrganizzativo, String codiceDipartimentoGestionale) throws ApplicationException, DaoException;
	public Set<UnitaOrganizzativa> getUnitaOrganizzativeAfferenti(String keyPianoOrganizzativo, String codiceDipartimentoGestionale, String codiceTipologiaStruttura, Timestamp dataInserimento) throws ApplicationException, DaoException;
	public UnitaOrganizzativa getUnitaOrganizzativaByKey(String key) throws ApplicationException, DaoException;
	public UnitaOrganizzativa getUnitaOrganizzativaByNaturalId(String keyPianoOrganizzativo, String codiceUnitaOrganizzativa, String codicePresidio) throws ApplicationException, DaoException;
	public UnitaOrganizzativa getUnitaOrganizzativaPreviousByNaturalId(String keyPianoOrganizzativo, String codiceUnitaOrganizzativa, String codicePresidio) throws ApplicationException, DaoException;
	public String generateProgressivo(String keyPianoOrganizzativo, String codicePresidio, String codiceUnitaOrganizzativa) throws ApplicationException, DaoException;
	public void changeDataApprovazione(String keyPianoOrganizzativo, String dataApprovazione) throws ApplicationException, DaoException;
	public void changeUnitaOrganizzativaLivello2ByUnitaOrganizzativaLivello1(String keyUnitaOrganizzativaLivello1, String codiceDipartimentoGestionale, String username) throws ApplicationException, DaoException;
	public void insert(UnitaOrganizzativa unitaOrganizzativa) throws ApplicationException, DaoException;
	public void modify(UnitaOrganizzativa unitaOrganizzativa) throws ApplicationException, DaoException;
	public void delete(UnitaOrganizzativa unitaOrganizzativa) throws ApplicationException, DaoException;
	public void deleteByKeyPianoOrganizzativo(String keyPianoOrganizzativo) throws ApplicationException, DaoException;
}