package it.ariaspa.poas.spring.services.impl;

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
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IProcessoPianoOrganizzativoDao;
import it.ariaspa.poas.model.entities.Ente;
import it.ariaspa.poas.model.entities.ProcessoPianoOrganizzativo;
import it.ariaspa.poas.spring.dto.ProcessoPianoOrganizzativoDto;
import it.ariaspa.poas.spring.services.IProcessoPianoOrganizzativoService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class ProcessoPianoOrganizzativoService implements IProcessoPianoOrganizzativoService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
    private IProcessoPianoOrganizzativoDao processoPianoOrganizzativoDao;
	
	@Override
	public Set<ProcessoPianoOrganizzativoDto> getDati(String codiceProcesso) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<ProcessoPianoOrganizzativoDto> resultsDto = new LinkedHashSet<>();
			
			Set<ProcessoPianoOrganizzativo> results = processoPianoOrganizzativoDao.getDati(codiceProcesso);
			if (Objects.nonNull(results)) {
				Iterator<ProcessoPianoOrganizzativo> itResults = results.iterator();
				while (itResults.hasNext()) {
					ProcessoPianoOrganizzativo result = itResults.next();
					
					Ente ente = result.getEnte();
					String codice = ente.getCodice();
					String descrizione = ente.getDescrizione();
					
					ProcessoPianoOrganizzativoDto resultDto = mapper.map(result, ProcessoPianoOrganizzativoDto.class);
					resultDto.getEnte().setDescrizioneEstesa(StringUtils.join(codice, GenericConstants.FLAG_CONCATENE_MINUS, descrizione));
					
					resultsDto.add(resultDto);
				}
			}
			
			return resultsDto;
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