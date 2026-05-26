package it.ariaspa.poas.www.attributes;

import java.io.Serializable;

public class ControlloAttribute implements Serializable {
	private static final long serialVersionUID = 413706776119987588L;
	
	private String uuid;
	
	public String getUuid() {
		return uuid;
	}
	
	public void setUuid(String uuid) {
		this.uuid = uuid;
	}
}