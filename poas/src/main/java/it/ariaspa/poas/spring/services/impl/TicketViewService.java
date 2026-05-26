package it.ariaspa.poas.spring.services.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

import org.apache.commons.collections.CollectionUtils;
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
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.model.dao.ITicketViewDao;
import it.ariaspa.poas.model.entities.TicketView;
import it.ariaspa.poas.spring.dto.TicketViewDto;
import it.ariaspa.poas.spring.services.ITicketViewService;

@Service
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class TicketViewService implements ITicketViewService {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private Mapper mapper;
	@Autowired
    private ITicketViewDao ticketViewDao;
	
	@Override
	public Set<TicketViewDto> getTicketByCodiceIdentificativo(String codiceIdentificativo) throws ApplicationException, ServiceException, DaoException {
		try {
			Set<TicketViewDto> ticketsDto = new LinkedHashSet<TicketViewDto>();
			
			Set<TicketView> tickets = ticketViewDao.getTicketByCodiceIdentificativo(codiceIdentificativo);
			if (CollectionUtils.isNotEmpty(tickets)) {
				Iterator<TicketView> iteratorTickets = tickets.iterator();
				while (iteratorTickets.hasNext()) {
					TicketView ticket = iteratorTickets.next();
					
					TicketViewDto ticketDto = mapper.map(ticket, TicketViewDto.class);
					ticketsDto.add(ticketDto);
				}
				
				ticketViewDao.deleteByCodiceIdentificativo(codiceIdentificativo);
			}
			
			return ticketsDto;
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