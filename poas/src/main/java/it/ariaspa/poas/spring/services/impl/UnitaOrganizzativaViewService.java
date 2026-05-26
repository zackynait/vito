package it.ariaspa.poas.spring.services.impl;

import java.sql.Timestamp;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.dozer.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IDipartimentoGestionaleDao;
import it.ariaspa.poas.model.dao.IStaffSourceDao;
import it.ariaspa.poas.model.dao.IUnitaOrganizzativaViewDao;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;
import it.ariaspa.poas.model.entities.StaffSource;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaView;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaViewDto;
import it.ariaspa.poas.spring.services.IUnitaOrganizzativaViewService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class UnitaOrganizzativaViewService implements IUnitaOrganizzativaViewService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
    private IDipartimentoGestionaleDao dipartimentoGestionaleDao;
	@Autowired
    private IStaffSourceDao staffSourceDao;
	@Autowired
    private IUnitaOrganizzativaViewDao unitaOrganizzativaViewDao;
	
	@Override
	public Long getUnitaOrganizzativeCountByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo) throws ApplicationException, ServiceException, DaoException {
		try {
			return unitaOrganizzativaViewDao.getUnitaOrganizzativeCountByFiltri(codiceDipartimentoGestionaleFilter, codiceFilter, descrizioneFilter, keyTipologiaStrutturaFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, keyCategoria, keyPianoOrganizzativo);
		} catch (ApplicationException exception) {
			throw exception;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
	
	@Override
	public Set<UnitaOrganizzativaViewDto> getUnitaOrganizzativeByFiltri(String codiceDipartimentoGestionaleFilter, String codiceFilter, String descrizioneFilter, String keyTipologiaStrutturaFilter, String keyAzioneFilter, String dataModificaDaFilter, String dataModificaAFilter, String keyCategoria, String keyPianoOrganizzativo, Long currentPage) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<UnitaOrganizzativaViewDto> unitaOrganizzativeViewDto = new LinkedHashSet<>();
			
			Set<UnitaOrganizzativaView> unitaOrganizzativeView = unitaOrganizzativaViewDao.getUnitaOrganizzativeByFiltri(codiceDipartimentoGestionaleFilter, codiceFilter, descrizioneFilter, keyTipologiaStrutturaFilter, keyAzioneFilter, dataModificaDaFilter, dataModificaAFilter, keyCategoria, keyPianoOrganizzativo, currentPage);
			if (Objects.nonNull(unitaOrganizzativeView)) {
				Iterator<UnitaOrganizzativaView> itUnitaOrganizzativeView = unitaOrganizzativeView.iterator();
				while (itUnitaOrganizzativeView.hasNext()) {
					UnitaOrganizzativaView unitaOrganizzativaView = itUnitaOrganizzativeView.next();
					
					String codiceTipologiaEnte = unitaOrganizzativaView.getPianoOrganizzativo().getEnte().getTipologiaEnte().getCodice();
					String codiceCategoriaStruttura = unitaOrganizzativaView.getCategoria().getCodice();
					String codiceCategoriaStrutturaTrascodificato = unitaOrganizzativaView.getCategoria().getConfig().getCodice();
					String codiceDipartimentoGestionale = unitaOrganizzativaView.getCodiceDipartimentoGestionale();
					String codiceUnitaOrganizzativa = unitaOrganizzativaView.getCodice();
					String descrizioneUnitaOrganizzativa = unitaOrganizzativaView.getDescrizione();
					Timestamp dataInserimento = unitaOrganizzativaView.getDataInserimento();
					
					UnitaOrganizzativaViewDto unitaOrganizzativaViewDto = mapper.map(unitaOrganizzativaView, UnitaOrganizzativaViewDto.class);
					unitaOrganizzativaViewDto.setDescrizioneEstesa(StringUtils.join(codiceUnitaOrganizzativa, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneUnitaOrganizzativa));
					
					if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIPARTIMENTALE)) {
						DipartimentoGestionale dipartimentoGestionale = dipartimentoGestionaleDao.getDipartimentoGestionaleByNaturalId(keyPianoOrganizzativo, codiceDipartimentoGestionale);
						String descrizioneDipartimentoGestionale = dipartimentoGestionale.getDescrizione();
						
						DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(dipartimentoGestionale, DipartimentoGestionaleDto.class);
						dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneDipartimentoGestionale));
						
						unitaOrganizzativaViewDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
					} else if (StringUtils.isNotEmpty(codiceCategoriaStrutturaTrascodificato) && StringUtils.equals(codiceCategoriaStrutturaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_STRUTTURA_DIREZIONALE)) {
						StaffSource staffSource = staffSourceDao.getStaff(codiceDipartimentoGestionale, codiceTipologiaEnte, codiceCategoriaStruttura, dataInserimento);
						String descrizioneStaff = staffSource.getDescrizione();
						
						DipartimentoGestionaleDto dipartimentoGestionaleDto = mapper.map(staffSource, DipartimentoGestionaleDto.class);
						dipartimentoGestionaleDto.setDescrizioneEstesa(StringUtils.join(codiceDipartimentoGestionale, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaff));
						
						unitaOrganizzativaViewDto.setDipartimentoGestionale(dipartimentoGestionaleDto);
					}

					unitaOrganizzativeViewDto.add(unitaOrganizzativaViewDto);
				}
			}
			
			return unitaOrganizzativeViewDto;
		} catch (ApplicationException exception) {
			throw exception;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}