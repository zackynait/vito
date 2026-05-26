package it.ariaspa.poas.app.generals.collections.closures;

import java.util.Set;

import org.apache.commons.collections4.Closure;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.app.generals.constants.GenericConstants;
import it.ariaspa.poas.spring.dto.MenuDto;
import it.ariaspa.poas.spring.dto.UtenteRuoloViewDto;

public class MenuLinkClosure implements Closure<MenuDto> {
	private Set<UtenteRuoloViewDto> utenteRuoliViewDto;
	
	public MenuLinkClosure(Set<UtenteRuoloViewDto> utenteRuoliViewDto) {
		this.utenteRuoliViewDto = utenteRuoliViewDto;
	}
	
	@Override
	public void execute(MenuDto menuDto) {
		if (StringUtils.isNotEmpty(menuDto.getLink())) {
			String menuLinkNormalized = StringUtils.substring(menuDto.getLink(), 0, StringUtils.indexOf(menuDto.getLink(), GenericConstants.FLAG_SLASH, 1)) + "/**";
			
			if (!utenteRuoliViewDto.stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny().get().getEndpointsAttivi().contains(menuLinkNormalized)) {
				utenteRuoliViewDto.stream().filter(utenteRuoloViewDto -> utenteRuoloViewDto.getFlagAttivo().compareTo(Boolean.TRUE) == 0).findAny().get().getEndpointsAttivi().add(menuLinkNormalized);
			}
		}
	}
}