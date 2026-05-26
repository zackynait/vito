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
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.IStaffSourceDao;
import it.ariaspa.poas.model.entities.StaffSource;
import it.ariaspa.poas.spring.dto.StaffSourceDto;
import it.ariaspa.poas.spring.services.IStaffSourceService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class StaffSourceService implements IStaffSourceService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
	private IStaffSourceDao staffSourceDao;
	
	@Override
	public Set<StaffSourceDto> getStaffs(String codiceTipologiaEnte, String codiceCategoria, Timestamp dataInserimento) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<StaffSourceDto> staffsDto = new LinkedHashSet<>();
			
			Set<StaffSource> staffs = staffSourceDao.getStaffs(codiceTipologiaEnte, codiceCategoria, dataInserimento);
			if (Objects.nonNull(staffs)) {
				Iterator<StaffSource> itStaffs = staffs.iterator();
				while (itStaffs.hasNext()) {
					StaffSource staffSource = itStaffs.next();
					
					String codiceStaffSource = staffSource.getCodice();
					String descrizioneStaffSource = staffSource.getDescrizione();
					
					StaffSourceDto staffSourceDto = mapper.map(staffSource, StaffSourceDto.class);
					staffSourceDto.setDescrizioneEstesa(StringUtils.join(codiceStaffSource, GenericConstants.FLAG_CONCATENE_MINUS, descrizioneStaffSource));

					staffsDto.add(staffSourceDto);
				}
			}
			
			return staffsDto;
		} catch (DaoException exception) {
			throw exception;
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw new ServiceException(exception.getMessage(), exception.getCause());
		}
	}
}