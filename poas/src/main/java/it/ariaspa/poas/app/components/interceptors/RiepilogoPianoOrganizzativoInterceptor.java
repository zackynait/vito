package it.ariaspa.poas.app.components.interceptors;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.generals.collections.predicates.PianoOrganizzativoFoundPredicate;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.PianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IMonitoraggioControlloViewService;
import it.ariaspa.poas.spring.services.IPianoOrganizzativoService;

@Component
public class RiepilogoPianoOrganizzativoInterceptor implements HandlerInterceptor {
	@Autowired
    private IEnteService enteService;
	@Autowired
    private IPianoOrganizzativoService pianoOrganizzativoService;
	@Autowired
    private IMonitoraggioControlloViewService monitoraggioControlloViewService;
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();

		String codiceTipologiaRuoloTrascodificato = utenteRuoloViewAttivoDto.get().getRuolo().getTipologiaRuolo().getConfig().getCodice();
		if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI.contains(codiceTipologiaRuoloTrascodificato)) {
			Set<EnteDto> enti = enteService.getEnti();

			if (Objects.nonNull(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_ENTE_KEY))) {
				EnteDto enteDto = enteService.getEnteByKey(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_ENTE_KEY));
				
				if (Objects.nonNull(enteDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY, enteDto.getKey());
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE, enteDto);
				
				Set<PianoOrganizzativoDto> pianiOrganizzativiDto = pianoOrganizzativoService.getPianiOrganizzativiByKeyEnte(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_ENTE_KEY));
				if (Objects.nonNull(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_PIANO_ORGANIZZATIVO_KEY))) {
					PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_PIANO_ORGANIZZATIVO_KEY));
					if (Objects.isNull(pianoOrganizzativoDto) && CollectionUtils.isNotEmpty(pianiOrganizzativiDto))
						pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
					if (Objects.nonNull(pianoOrganizzativoDto)) pianoOrganizzativoDto.setUltimoMonitoraggioControllo(monitoraggioControlloViewService.getUltimoMonitoraggioControllo(pianoOrganizzativoDto.getKey()));

					if (Objects.nonNull(pianoOrganizzativoDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY, pianoOrganizzativoDto.getKey());
					request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO, pianoOrganizzativoDto);
				} else if (Objects.isNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY))) {
					if (CollectionUtils.isNotEmpty(pianiOrganizzativiDto)) {
						PianoOrganizzativoDto pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
						if (Objects.isNull(pianoOrganizzativoDto)) pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
						if (Objects.nonNull(pianoOrganizzativoDto)) pianoOrganizzativoDto.setUltimoMonitoraggioControllo(monitoraggioControlloViewService.getUltimoMonitoraggioControllo(pianoOrganizzativoDto.getKey()));

						if (Objects.nonNull(pianoOrganizzativoDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY, pianoOrganizzativoDto.getKey());
						request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO, pianoOrganizzativoDto);
					}
				}
				
				request.setAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_PIANI_ORGANIZZATIVI, pianiOrganizzativiDto);
			} else if (Objects.nonNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY))) {
				String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE, enteService.getEnteByKey(keyEnte));
				
				Set<PianoOrganizzativoDto> pianiOrganizzativiDto = pianoOrganizzativoService.getPianiOrganizzativiByKeyEnte(keyEnte);
				if (Objects.nonNull(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_PIANO_ORGANIZZATIVO_KEY))) {
					PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_PIANO_ORGANIZZATIVO_KEY));
					if (Objects.isNull(pianoOrganizzativoDto) && CollectionUtils.isNotEmpty(pianiOrganizzativiDto))
						pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
					if (Objects.nonNull(pianoOrganizzativoDto)) pianoOrganizzativoDto.setUltimoMonitoraggioControllo(monitoraggioControlloViewService.getUltimoMonitoraggioControllo(pianoOrganizzativoDto.getKey()));

					if (Objects.nonNull(pianoOrganizzativoDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY, pianoOrganizzativoDto.getKey());
					request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO, pianoOrganizzativoDto);
				} else if (Objects.isNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY))) {
					if (CollectionUtils.isNotEmpty(pianiOrganizzativiDto)) {
						PianoOrganizzativoDto pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
						if (Objects.isNull(pianoOrganizzativoDto)) pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
						if (Objects.nonNull(pianoOrganizzativoDto)) pianoOrganizzativoDto.setUltimoMonitoraggioControllo(monitoraggioControlloViewService.getUltimoMonitoraggioControllo(pianoOrganizzativoDto.getKey()));

						if (Objects.nonNull(pianoOrganizzativoDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY, pianoOrganizzativoDto.getKey());
						request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO, pianoOrganizzativoDto);
					}
				} else if (Objects.nonNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY))) {
					String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
					
					PianoOrganizzativoDto pianoOrganizzativoDto = (PianoOrganizzativoDto) CollectionUtils.find(pianiOrganizzativiDto, new PianoOrganizzativoFoundPredicate(keyPianoOrganizzativo));
					if (Objects.nonNull(pianoOrganizzativoDto)) pianoOrganizzativoDto.setUltimoMonitoraggioControllo(monitoraggioControlloViewService.getUltimoMonitoraggioControllo(pianoOrganizzativoDto.getKey()));

					request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO, pianoOrganizzativoDto);
				}
				
				request.setAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_PIANI_ORGANIZZATIVI, pianiOrganizzativiDto);
			}
			
			request.setAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ENTI, enti);
		} else if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato)) {
			EnteDto enteDto = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo();

			if (Objects.nonNull(enteDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY, enteDto.getKey());
			request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE, enteDto);
			
			Set<PianoOrganizzativoDto> pianiOrganizzativiDto = pianoOrganizzativoService.getPianiOrganizzativiByKeyEnte(enteDto.getKey());
			if (Objects.nonNull(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_PIANO_ORGANIZZATIVO_KEY))) {
				PianoOrganizzativoDto pianoOrganizzativoDto = pianoOrganizzativoService.getPianoOrganizzativoByKey(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_PIANO_ORGANIZZATIVO_KEY));
				if (Objects.isNull(pianoOrganizzativoDto) && CollectionUtils.isNotEmpty(pianiOrganizzativiDto))
					pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
				if (Objects.nonNull(pianoOrganizzativoDto)) pianoOrganizzativoDto.setUltimoMonitoraggioControllo(monitoraggioControlloViewService.getUltimoMonitoraggioControllo(pianoOrganizzativoDto.getKey()));

				if (Objects.nonNull(pianoOrganizzativoDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY, pianoOrganizzativoDto.getKey());
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO, pianoOrganizzativoDto);
			} else if (Objects.isNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY))) {
				PianoOrganizzativoDto pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
				if (Objects.isNull(pianoOrganizzativoDto) && CollectionUtils.isNotEmpty(pianiOrganizzativiDto))
					pianoOrganizzativoDto = pianiOrganizzativiDto.iterator().next();
				if (Objects.nonNull(pianoOrganizzativoDto)) pianoOrganizzativoDto.setUltimoMonitoraggioControllo(monitoraggioControlloViewService.getUltimoMonitoraggioControllo(pianoOrganizzativoDto.getKey()));

				if (Objects.nonNull(pianoOrganizzativoDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY, pianoOrganizzativoDto.getKey());
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO, pianoOrganizzativoDto);
			} else if (Objects.nonNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY))) {
				String keyPianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO_KEY);
				
				PianoOrganizzativoDto pianoOrganizzativoDto = (PianoOrganizzativoDto) CollectionUtils.find(pianiOrganizzativiDto, new PianoOrganizzativoFoundPredicate(keyPianoOrganizzativo));
				if (Objects.nonNull(pianoOrganizzativoDto)) pianoOrganizzativoDto.setUltimoMonitoraggioControllo(monitoraggioControlloViewService.getUltimoMonitoraggioControllo(pianoOrganizzativoDto.getKey()));
				
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO, pianoOrganizzativoDto);
			}
			
			request.setAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_PIANI_ORGANIZZATIVI, pianiOrganizzativiDto);
		}
		
		return true;
	}
	
	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
	}
	
	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception exception) throws Exception {
	}
}