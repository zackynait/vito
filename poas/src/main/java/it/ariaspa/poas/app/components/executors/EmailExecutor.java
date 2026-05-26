package it.ariaspa.poas.app.components.executors;

import javax.mail.internet.MimeMessage;

import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.CharEncoding;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import it.ariaspa.poas.app.exceptions.ApplicationException;
import it.ariaspa.poas.app.exceptions.DaoException;
import it.ariaspa.poas.app.generals.constants.SpringConstants;

@Component
@Transactional(transactionManager=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER, rollbackFor={ApplicationException.class, DaoException.class, Exception.class})
public class EmailExecutor {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Autowired
	private JavaMailSender mailSender;
	
	@Async(value=SpringConstants.BEAN_EMAIL_TASK_EXECUTOR)
	public void send(String mittente, String[] destinatari, String[] destinatariCC, String[] destinatariCCN, String oggetto, String testo) {
		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			
			MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, CharEncoding.UTF_8);
			mimeMessageHelper.setFrom(mittente);
			mimeMessageHelper.setTo(destinatari); 
			if (!ArrayUtils.isEmpty(destinatariCC)) mimeMessageHelper.setCc(destinatariCC); 
			if (!ArrayUtils.isEmpty(destinatariCCN)) mimeMessageHelper.setBcc(destinatariCCN); 
			mimeMessageHelper.setSubject(oggetto); 
			mimeMessageHelper.setText(testo, true);
			
			mailSender.send(mimeMessage);
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
		}
	}
}