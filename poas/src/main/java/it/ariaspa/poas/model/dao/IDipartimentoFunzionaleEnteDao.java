package it.ariaspa.poas.model.dao;

import java.util.Set;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.model.entities.DipartimentoFunzionaleEnte;

public interface IDipartimentoFunzionaleEnteDao {
	public Character getFlagRiepilogoPianoOrganizzativoProposto(String keyDipartimentoFunzionale) throws ApplicationException, DaoException;
	public Set<String> getEntiNonCapofilaByDipartimentoFunzionaleKey(String keyDipartimentoFunzionale) throws ApplicationException, DaoException;
	public DipartimentoFunzionaleEnte getDipartimentoFunzionaleEnteByNaturalId(String keyDipartimentoFunzionale, String keyEnte) throws ApplicationException, DaoException;
	public String getFlagRiepilogoAccettazioneByNaturalId(String keyDipartimentoFunzionale, String keyEnte) throws ApplicationException, DaoException;
	public void changeFlagAccettazioneByNaturalId(String keyDipartimentoFunzionale, String keyEnte, String flagAccettazione) throws ApplicationException, DaoException;
}