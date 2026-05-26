package it.ariaspa.poas.app.generals.collections.predicates;

import java.util.Objects;

import org.apache.commons.collections.Predicate;
import org.apache.commons.lang3.StringUtils;

import it.ariaspa.poas.model.entities.Menu;
import it.ariaspa.poas.spring.dto.MenuDto;

public class MenuEqualsPredicate implements Predicate {
	private String link;
	
	public MenuEqualsPredicate(String link) {
		this.link = link;
	}
	
	@Override
	public boolean evaluate(Object object) {
		if (object instanceof MenuDto) {
			MenuDto menuDto = (MenuDto) object;
			
			if (Objects.nonNull(menuDto)) {
				String link = menuDto.getLink();
				if (StringUtils.contains(this.link, link)) return true;
			}	
		} else if (object instanceof Menu) {
			Menu menu = (Menu) object;
			
			if (Objects.nonNull(menu)) {
				String link = menu.getLink();
				if (StringUtils.contains(this.link, link)) return true;
			}	
		}
		
		return false;
	}
}