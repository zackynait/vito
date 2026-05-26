package it.ariaspa.poas.app.components.interceptors;

import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.generals.collections.predicates.RilevazionePianoOrganizzativoFoundPredicate;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.spring.dto.EnteDto;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.spring.services.IEnteService;
import it.ariaspa.poas.spring.services.IRilevazionePianoOrganizzativoService;

@Component
public class RiepilogoRilevazioneInterceptor implements HandlerInterceptor {
	@Autowired
    private IEnteService enteService;
	@Autowired
    private IRilevazionePianoOrganizzativoService rilevazionePianoOrganizzativoService;
	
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
				
				Set<RilevazionePianoOrganizzativoDto> rilevazioniPianiOrganizzativiDto = rilevazionePianoOrganizzativoService.getRilevazioniPianoOrganizzativoByKeyEnte(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_ENTE_KEY));
				if (Objects.nonNull(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_RILEVAZIONE_KEY))) {
					RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazionePianoOrganizzativoService.getRilevazionePianoOrganizzativoByKey(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_RILEVAZIONE_KEY));
					if (Objects.isNull(rilevazionePianoOrganizzativoDto) && CollectionUtils.isNotEmpty(rilevazioniPianiOrganizzativiDto))
						rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();

					if (Objects.nonNull(rilevazionePianoOrganizzativoDto)) {
						rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativoDto.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
						rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);

						request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY, rilevazionePianoOrganizzativoDto.getKey());
					}
					
					request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE, rilevazionePianoOrganizzativoDto);
				} else if (Objects.isNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY))) {
					if (CollectionUtils.isNotEmpty(rilevazioniPianiOrganizzativiDto)) {
						RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();
						if (Objects.isNull(rilevazionePianoOrganizzativoDto)) rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();
						
						if (Objects.nonNull(rilevazionePianoOrganizzativoDto)) {
							rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativoDto.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
							rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);

							request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY, rilevazionePianoOrganizzativoDto.getKey());
						}
						
						request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE, rilevazionePianoOrganizzativoDto);
					}
				}
				
				request.setAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_RILEVAZIONI, rilevazioniPianiOrganizzativiDto);
			} else if (Objects.nonNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY))) {
				String keyEnte = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY);
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE, enteService.getEnteByKey(keyEnte));
				
				Set<RilevazionePianoOrganizzativoDto> rilevazioniPianiOrganizzativiDto = rilevazionePianoOrganizzativoService.getRilevazioniPianoOrganizzativoByKeyEnte(keyEnte);
				if (Objects.nonNull(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_RILEVAZIONE_KEY))) {
					RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazionePianoOrganizzativoService.getRilevazionePianoOrganizzativoByKey(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_RILEVAZIONE_KEY));
					if (Objects.isNull(rilevazionePianoOrganizzativoDto) && CollectionUtils.isNotEmpty(rilevazioniPianiOrganizzativiDto))
						rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();

					if (Objects.nonNull(rilevazionePianoOrganizzativoDto)) {
						rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativoDto.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
						rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);

						request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY, rilevazionePianoOrganizzativoDto.getKey());
					}
					
					request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE, rilevazionePianoOrganizzativoDto);
				} else if (Objects.isNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY))) {
					if (CollectionUtils.isNotEmpty(rilevazioniPianiOrganizzativiDto)) {
						RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();
						if (Objects.isNull(rilevazionePianoOrganizzativoDto)) rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();
						
						if (Objects.nonNull(rilevazionePianoOrganizzativoDto)) {
							rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativoDto.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
							rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);

							request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY, rilevazionePianoOrganizzativoDto.getKey());
						}
						
						request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE, rilevazionePianoOrganizzativoDto);
					}
				} else if (Objects.nonNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY))) {
					String keyRilevazionePianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY);
					
					RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = (RilevazionePianoOrganizzativoDto) CollectionUtils.find(rilevazioniPianiOrganizzativiDto, new RilevazionePianoOrganizzativoFoundPredicate(keyRilevazionePianoOrganizzativo));
					if (Objects.nonNull(rilevazionePianoOrganizzativoDto)) {
						rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativoDto.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
						rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
					}
					
					request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE, rilevazionePianoOrganizzativoDto);
				}
				
				request.setAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_RILEVAZIONI, rilevazioniPianiOrganizzativiDto);
			}
			
			request.setAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_ENTI, enti);
		} else if (StringUtils.isNotEmpty(codiceTipologiaRuoloTrascodificato) && ConfigConstants.CONFIG_RUOLI_UTENTI.contains(codiceTipologiaRuoloTrascodificato)) {
			EnteDto enteDto = utenteRuoloViewAttivoDto.get().getRuolo().getEnteAttivo();
			
			if (Objects.nonNull(enteDto)) request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE_KEY, enteDto.getKey());
			request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_ENTE, enteDto);
			
			Set<RilevazionePianoOrganizzativoDto> rilevazioniPianiOrganizzativiDto = rilevazionePianoOrganizzativoService.getRilevazioniPianoOrganizzativoByKeyEnte(enteDto.getKey());
			if (Objects.nonNull(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_RILEVAZIONE_KEY))) {
				RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazionePianoOrganizzativoService.getRilevazionePianoOrganizzativoByKey(request.getParameter(AttributeConstants.PARAMETER_GLOBAL_RILEVAZIONE_KEY));
				if (Objects.isNull(rilevazionePianoOrganizzativoDto) && CollectionUtils.isNotEmpty(rilevazioniPianiOrganizzativiDto))
					rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();

				if (Objects.nonNull(rilevazionePianoOrganizzativoDto)) {
					rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativoDto.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
					rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
					
					request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY, rilevazionePianoOrganizzativoDto.getKey());
				}
				
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE, rilevazionePianoOrganizzativoDto);
			} else if (Objects.isNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY))) {
				RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();
				if (Objects.isNull(rilevazionePianoOrganizzativoDto) && CollectionUtils.isNotEmpty(rilevazioniPianiOrganizzativiDto))
					rilevazionePianoOrganizzativoDto = rilevazioniPianiOrganizzativiDto.iterator().next();

				if (Objects.nonNull(rilevazionePianoOrganizzativoDto)) {
					rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativoDto.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
					rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
					
					request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY, rilevazionePianoOrganizzativoDto.getKey());
				}
				
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE, rilevazionePianoOrganizzativoDto);
			} else if (Objects.nonNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY))) {
				String keyRilevazionePianoOrganizzativo = (String) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE_KEY);
				
				RilevazionePianoOrganizzativoDto rilevazionePianoOrganizzativoDto = (RilevazionePianoOrganizzativoDto) CollectionUtils.find(rilevazioniPianiOrganizzativiDto, new RilevazionePianoOrganizzativoFoundPredicate(keyRilevazionePianoOrganizzativo));
				
				if (Objects.nonNull(rilevazionePianoOrganizzativoDto)) {
					rilevazionePianoOrganizzativoDto.setFlagCoperturaStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) && StringUtils.equals(rilevazionePianoOrganizzativoDto.getStatoRilevazione().getConfig().getCodice(), ConfigConstants.CONFIG_CODICE_STATO_RILEVAZIONE_NON_COMPLETO) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
					rilevazionePianoOrganizzativoDto.setFlagMonitoraggioStatoAttivo((DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT).after(DateUtils.truncate(new Date(), Calendar.DATE)) || DateUtils.truncate(DateUtils.parseDate(rilevazionePianoOrganizzativoDto.getDataScadenza(), GenericConstants.FORMAT_DATE_DEFAULT), Calendar.DATE).equals(DateUtils.truncate(new Date(), Calendar.DATE))) ? GenericConstants.FLAG_Y : GenericConstants.FLAG_N);
				}
				
				request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_RILEVAZIONE, rilevazionePianoOrganizzativoDto);
			}
			
			request.setAttribute(AttributeConstants.ATTRIBUTE_GLOBAL_RILEVAZIONI, rilevazioniPianiOrganizzativiDto);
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