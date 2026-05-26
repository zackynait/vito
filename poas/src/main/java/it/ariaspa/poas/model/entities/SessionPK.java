package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class SessionPK implements Serializable {
	private static final long serialVersionUID = 888903190567442877L;
	
	private String codice;
	private String username;

	public SessionPK() {}
	
    public SessionPK(String codice, String username) {
    	this.codice = codice;
    	this.username = username;
    }
    
	public String getCodice() {
		return codice;
	}

	public void setCodice(String codice) {
		this.codice = codice;
	}
	
	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}

	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	SessionPK sessionPK = (SessionPK) object;
    	return Objects.equals(this.codice, sessionPK.codice) && Objects.equals(this.username, sessionPK.username);
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.codice, this.username);
	}
}