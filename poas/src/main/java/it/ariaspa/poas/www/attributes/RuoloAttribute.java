package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class RuoloAttribute implements Serializable {
	private static final long serialVersionUID = 736989063266296387L;

	private String key;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
}