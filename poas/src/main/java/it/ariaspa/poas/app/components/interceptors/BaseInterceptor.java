package it.ariaspa.poas.app.components.interceptors;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.StringWriter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.CharEncoding;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import it.ariaspa.poas.app.generals.collections.predicates.MenuEqualsPredicate;
import it.ariaspa.poas.app.generals.constants.AttributeConstants;
import it.ariaspa.poas.app.generals.constants.ConfigConstants;
import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;
import it.ariaspa.poas.spring.dto.UtenteViewDto;
import it.ariaspa.poas.www.attributes.MenuAttribute;

@Component
public class BaseInterceptor implements HandlerInterceptor {
	private Logger logger = LogManager.getLogger(getClass().getName());
	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		try {
			if (!(SecurityContextHolder.getContext().getAuthentication() instanceof AnonymousAuthenticationToken)) {
				Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();

				Set<MenuDto> menus = utenteRuoloViewAttivoDto.get().getRuolo().getMenus();
				MenuDto menuDto = (MenuDto) CollectionUtils.find(menus, new MenuEqualsPredicate(StringUtils.join(request.getContextPath(), request.getRequestURI())));
				
				if (StringUtils.equals(request.getMethod(), HttpMethod.GET.name()) && Objects.nonNull(menuDto))
					request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU, menuDto);
			
				String codiceTipologiaRuoloTrascodificato = utenteRuoloViewAttivoDto.get().getRuolo().getTipologiaRuolo().getConfig().getCodice();
				request.setAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC, codiceTipologiaRuoloTrascodificato);
			}
			
			request.getSession().setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_URL, StringUtils.remove(request.getRequestURI(), request.getContextPath()));
			request.setAttribute(AttributeConstants.ATTRIBUTE_CURRENT_DATE, Long.valueOf(System.currentTimeMillis()));
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}

		return true;
	}
	
	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
		try {
			if (!(SecurityContextHolder.getContext().getAuthentication() instanceof AnonymousAuthenticationToken)) {
				Optional<UtenteRuoloViewDto> utenteRuoloViewAttivoDto = ((UtenteViewDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUtenteRuoli().stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny();
				
				String codiceTipologiaRuoloTrascodificato = utenteRuoloViewAttivoDto.get().getRuolo().getTipologiaRuolo().getConfig().getCodice();
				request.setAttribute(AttributeConstants.ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC, codiceTipologiaRuoloTrascodificato);

				Set<MenuDto> menus = utenteRuoloViewAttivoDto.get().getRuolo().getMenus();
				Set<MenuDto> verticalMenus = menus.parallelStream().filter(menuDto -> menuDto.getTipologiaMenu().getConfig().getCodice().equals(ConfigConstants.CONFIG_CODICE_TIPO_MENU_VERTICALE)).collect(Collectors.toSet());
				List<MenuDto> horizontalMenus = menus.stream().filter(menuDto -> menuDto.getTipologiaMenu().getConfig().getCodice().equals(ConfigConstants.CONFIG_CODICE_TIPO_MENU_ORIZZONTALE)).sorted((item1_MenuDto, item2_MenuDto) -> item1_MenuDto.getOrdine().compareTo(item2_MenuDto.getOrdine())).collect(Collectors.toList());
				
				if (Objects.nonNull(verticalMenus)) {
					MenuAttribute menuAttribute = new MenuAttribute();
					menuAttribute.setMenu(verticalMenus);
					
					ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
					
					Marshaller marshaller = JAXBContext.newInstance(MenuAttribute.class).createMarshaller();
					marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
					marshaller.setProperty(Marshaller.JAXB_ENCODING, CharEncoding.UTF_8);
					marshaller.marshal(menuAttribute, byteArrayOutputStream);
					
					StringWriter writer = new StringWriter();
		
					TransformerFactory transformerFactory = TransformerFactory.newInstance();
					Transformer transformer = transformerFactory.newTransformer(new StreamSource(request.getServletContext().getResourceAsStream(GenericConstants.PATH_XSLT_TEMPLATE_MENU)));
					if (Objects.nonNull(request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU))) transformer.setParameter(AttributeConstants.PARAMETER_XSLT_CODICE_MENU, ((MenuDto) request.getSession().getAttribute(AttributeConstants.ATTRIBUTE_SESSION_MENU)).getCodice());
					else transformer.setParameter(AttributeConstants.PARAMETER_XSLT_CODICE_MENU, StringUtils.EMPTY);
					transformer.setParameter(AttributeConstants.PARAMETER_XSLT_CONTEXT_PATH, request.getContextPath());
					transformer.transform(new StreamSource(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())), new StreamResult(writer));
					
					request.setAttribute(AttributeConstants.ATTRIBUTE_MENU_VERTICAL, writer);
				}
				
				if (Objects.nonNull(horizontalMenus)) 
					request.setAttribute(AttributeConstants.ATTRIBUTE_MENU_HORIZONTAL, horizontalMenus);
			}
		} catch (Exception exception) {
			logger.error(ExceptionUtils.getStackTrace(exception));
			throw exception;
		}
	}
	
	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception exception) throws Exception {
	}
}