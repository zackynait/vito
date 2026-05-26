package it.ariaspa.poas.spring.services.impl;

import java.sql.Timestamp;
import java.util.Objects;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.dozer.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.exceptions.ServiceException;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.ICategoriaDao;
import it.ariaspa.poas.model.dao.IConfigDao;
import it.ariaspa.poas.model.dao.ICoperturaDipartimentoFunzionaleDao;
import it.ariaspa.poas.model.dao.ICoperturaDipartimentoGestionaleDao;
import it.ariaspa.poas.model.dao.ITipologiaCoperturaRelDao;
import it.ariaspa.poas.model.entities.Categoria;
import it.ariaspa.poas.model.entities.Config;
import it.ariaspa.poas.model.entities.CoperturaDipartimentoFunzionale;
import it.ariaspa.poas.model.entities.CoperturaDipartimentoGestionale;
import it.ariaspa.poas.model.entities.Direzione;
import it.ariaspa.poas.model.entities.TipologiaCopertura;
import it.ariaspa.poas.model.entities.TipologiaCoperturaRel;
import it.ariaspa.poas.spring.dto.CategoriaDto;
import it.ariaspa.poas.spring.dto.CoperturaDipartimentoDto;
import it.ariaspa.poas.spring.dto.DirezioneDto;
import it.ariaspa.poas.spring.dto.TipologiaCoperturaDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.ICoperturaDipartimentoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class CoperturaDipartimentoService implements ICoperturaDipartimentoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IConfigDao configDao;
	@Autowired
	private ICategoriaDao categoriaDao;
	@Autowired
	private ITipologiaCoperturaRelDao tipologiaCoperturaRelDao;
	@Autowired
	private ICoperturaDipartimentoGestionaleDao coperturaDipartimentoGestionaleDao;
	@Autowired
	private ICoperturaDipartimentoFunzionaleDao coperturaDipartimentoFunzionaleDao;
	
	@Override
	public CoperturaDipartimentoDto getCoperturaDipartimentoGestionaleByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			CoperturaDipartimentoGestionale coperturaDipartimentoGestionale = coperturaDipartimentoGestionaleDao.getCoperturaByKey(key);
			
			CoperturaDipartimentoDto coperturaDipartimentoDto = null;
			if (Objects.nonNull(coperturaDipartimentoGestionale)) {
				coperturaDipartimentoDto = mapper.map(coperturaDipartimentoGestionale, CoperturaDipartimentoDto.class);
				coperturaDipartimentoDto.setCodice(coperturaDipartimentoGestionale.getDipartimentoGestionale().getCodice());
				coperturaDipartimentoDto.setDescrizione(coperturaDipartimentoGestionale.getDipartimentoGestionale().getDescrizione());
				
				if (Objects.nonNull(coperturaDipartimentoGestionale.getTipologiaCopertura())) {
					String keyTipologiaCopertura = coperturaDipartimentoGestionale.getTipologiaCopertura().getKey();
					Config configCategoriaMonitoraggioDipartimenti = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_CATEGORIA_MONITORAGGIO_DIPARTIMENTI);
					String dataRilevazione = coperturaDipartimentoDto.getRilevazionePianoOrganizzativo().getRilevazione().getDataRilevazione();
					
					TipologiaCoperturaRel tipologiaCoperturaRel = tipologiaCoperturaRelDao.getTipologiaCoperturaByNaturalId(keyTipologiaCopertura, configCategoriaMonitoraggioDipartimenti.getCodiceRiferimento(), dataRilevazione);
					coperturaDipartimentoDto.getTipologiaCopertura().setFlagTitolareAttivo(tipologiaCoperturaRel.getFlagTitolareAttivo());
				}
				
				Config configCategoriaDipartimentiGestionali = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_GESTIONALI);
				Categoria categoriaDipartimentiGestionali = categoriaDao.getCategoriaByKey(configCategoriaDipartimentiGestionali.getCodiceRiferimento());
				
				if (Objects.nonNull(categoriaDipartimentiGestionali)) {
					CategoriaDto categoriaDipartimentiGestionaliDto = mapper.map(categoriaDipartimentiGestionali, CategoriaDto.class);
					coperturaDipartimentoDto.setCategoria(categoriaDipartimentiGestionaliDto);
				}
				
				Direzione direzione = coperturaDipartimentoGestionale.getDipartimentoGestionale().getDirezione();
				if (Objects.nonNull(direzione)) {
					DirezioneDto direzioneDto = mapper.map(direzione, DirezioneDto.class);
					coperturaDipartimentoDto.setDirezione(direzioneDto);
				}
				
				if (Objects.nonNull(coperturaDipartimentoGestionale.getDipartimentoGestionale().getDataAttuazione()))
					coperturaDipartimentoDto.setDataAttuazione(DateFormatUtils.format(coperturaDipartimentoGestionale.getDipartimentoGestionale().getDataAttuazione(), GenericConstants.FORMAT_DATE_DEFAULT));
				if (Objects.nonNull(coperturaDipartimentoGestionale.getDipartimentoGestionale().getDataTermine()))
					coperturaDipartimentoDto.setDataTermine(DateFormatUtils.format(coperturaDipartimentoGestionale.getDipartimentoGestionale().getDataTermine(), GenericConstants.FORMAT_DATE_DEFAULT));
			}
			
			return coperturaDipartimentoDto;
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
	public CoperturaDipartimentoDto getCoperturaDipartimentoFunzionaleByKey(String key) throws ApplicationException, ServiceException, DaoException {
		try {
			CoperturaDipartimentoFunzionale coperturaDipartimentoFunzionale = coperturaDipartimentoFunzionaleDao.getCoperturaByKey(key);
			
			CoperturaDipartimentoDto coperturaDipartimentoDto = null;
			if (Objects.nonNull(coperturaDipartimentoFunzionale)) {
				coperturaDipartimentoDto = mapper.map(coperturaDipartimentoFunzionale, CoperturaDipartimentoDto.class);
				coperturaDipartimentoDto.setCodice(coperturaDipartimentoFunzionale.getDipartimentoFunzionale().getCodice());
				coperturaDipartimentoDto.setDescrizione(coperturaDipartimentoFunzionale.getDipartimentoFunzionale().getDescrizione());
				
				if (Objects.nonNull(coperturaDipartimentoFunzionale.getTipologiaCopertura())) {
					String keyTipologiaCopertura = coperturaDipartimentoFunzionale.getTipologiaCopertura().getKey();
					Config configCategoriaMonitoraggioDipartimenti = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_CATEGORIA_MONITORAGGIO_DIPARTIMENTI);
					String dataRilevazione = coperturaDipartimentoDto.getRilevazionePianoOrganizzativo().getRilevazione().getDataRilevazione();
					
					TipologiaCoperturaRel tipologiaCoperturaRel = tipologiaCoperturaRelDao.getTipologiaCoperturaByNaturalId(keyTipologiaCopertura, configCategoriaMonitoraggioDipartimenti.getCodiceRiferimento(), dataRilevazione);
					coperturaDipartimentoDto.getTipologiaCopertura().setFlagTitolareAttivo(tipologiaCoperturaRel.getFlagTitolareAttivo());
				}
				
				Config configCategoriaDipartimentiFunzionaliAziendali = configDao.getConfigByCodice(ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_FUNZIONALE_AZIENDALE);
				Categoria categoriaDipartimentiFunzionaliAziendali = categoriaDao.getCategoriaByKey(configCategoriaDipartimentiFunzionaliAziendali.getCodiceRiferimento());
				
				if (Objects.nonNull(categoriaDipartimentiFunzionaliAziendali)) {
					CategoriaDto categoriaDipartimentiFunzionaliAziendaliDto = mapper.map(categoriaDipartimentiFunzionaliAziendali, CategoriaDto.class);
					coperturaDipartimentoDto.setCategoria(categoriaDipartimentiFunzionaliAziendaliDto);
				}
				
				Direzione direzione = coperturaDipartimentoFunzionale.getDipartimentoFunzionale().getDirezione();
				if (Objects.nonNull(direzione)) {
					DirezioneDto direzioneDto = mapper.map(direzione, DirezioneDto.class);
					coperturaDipartimentoDto.setDirezione(direzioneDto);
				}
				
				if (Objects.nonNull(coperturaDipartimentoFunzionale.getDipartimentoFunzionale().getDataAttuazione()))
					coperturaDipartimentoDto.setDataAttuazione(DateFormatUtils.format(coperturaDipartimentoFunzionale.getDipartimentoFunzionale().getDataAttuazione(), GenericConstants.FORMAT_DATE_DEFAULT));
				if (Objects.nonNull(coperturaDipartimentoFunzionale.getDipartimentoFunzionale().getDataTermine()))
					coperturaDipartimentoDto.setDataTermine(DateFormatUtils.format(coperturaDipartimentoFunzionale.getDipartimentoFunzionale().getDataTermine(), GenericConstants.FORMAT_DATE_DEFAULT));
			}
			
			return coperturaDipartimentoDto;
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
	public void modify(CoperturaDipartimentoDto coperturaDipartimentoDto) throws ApplicationException, ServiceException, DaoException {
		try {
			UtenteViewDto utenteViewDto = (UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			TipologiaCoperturaDto tipologiaCoperturaDto = coperturaDipartimentoDto.getTipologiaCopertura();
			TipologiaCopertura tipologiaCopertura = mapper.map(tipologiaCoperturaDto, TipologiaCopertura.class);
			
			String codiceCategoriaTrascodificato = coperturaDipartimentoDto.getCategoria().getConfig().getCodice();
			if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_GESTIONALI)) {
				CoperturaDipartimentoGestionale coperturaDipartimentoGestionale = coperturaDipartimentoGestionaleDao.getCoperturaByKey(coperturaDipartimentoDto.getKey());
				coperturaDipartimentoGestionale.setTipologiaCopertura(tipologiaCopertura);
				coperturaDipartimentoGestionale.setNominativoTitolare(coperturaDipartimentoDto.getNominativoTitolare());
				coperturaDipartimentoGestionale.setCodiceFiscaleTitolare(coperturaDipartimentoDto.getCodiceFiscaleTitolare());
				coperturaDipartimentoGestionale.setDataModifica(new Timestamp(System.currentTimeMillis()));
				coperturaDipartimentoGestionale.setUtenteModifica(utenteViewDto.getUsername());
				
				coperturaDipartimentoGestionaleDao.modify(coperturaDipartimentoGestionale);
			} else if (StringUtils.equals(codiceCategoriaTrascodificato, ConfigConstants.CONFIG_CODICE_CATEGORIA_DIP_FUNZIONALE_AZIENDALE)) {
				CoperturaDipartimentoFunzionale coperturaDipartimentoFunzionale = coperturaDipartimentoFunzionaleDao.getCoperturaByKey(coperturaDipartimentoDto.getKey());
				coperturaDipartimentoFunzionale.setTipologiaCopertura(tipologiaCopertura);
				coperturaDipartimentoFunzionale.setNominativoTitolare(coperturaDipartimentoDto.getNominativoTitolare());
				coperturaDipartimentoFunzionale.setCodiceFiscaleTitolare(coperturaDipartimentoDto.getCodiceFiscaleTitolare());
				coperturaDipartimentoFunzionale.setDataModifica(new Timestamp(System.currentTimeMillis()));
				coperturaDipartimentoFunzionale.setUtenteModifica(utenteViewDto.getUsername());
				
				coperturaDipartimentoFunzionaleDao.modify(coperturaDipartimentoFunzionale);
			}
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