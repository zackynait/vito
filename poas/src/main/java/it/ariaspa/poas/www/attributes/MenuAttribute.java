package it.ariaspa.poas.www.attributes;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

import it.ariaspa.poas.spring.dto.MenuDto;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name="menus")
public class MenuAttribute implements Serializable {
	private static final long serialVersionUID = -8015911985683448223L;

	@XmlElement(name="menu")
	private Set<MenuDto> menu = new LinkedHashSet<>();

	public MenuAttribute() {}
	
	public Set<MenuDto> getMenu() {
		return menu;
	}
	
	public void setMenu(Set<MenuDto> menu) {
		this.menu = menu;
	}
}