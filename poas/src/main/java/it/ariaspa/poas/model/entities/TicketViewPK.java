package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class TicketViewPK implements Serializable {
	private static final long serialVersionUID = -5085514395334144058L;

	@Column(name="TICKET_IDAPP")
	private String idApplicazione;
	
	@Column(name="TICKET_IDPORTAL")
	private String idPortale;
	
	@Column(name="TICKET_NUM")
	private String codiceIdentificativo;
	
	@Column(name="TICKET_DATA_CREAZIONE")
	private Timestamp dataCreazione;
	
	@Column(name="TICKET_ATTRIBUTO")
	private String attributo;
	
	public TicketViewPK() {}
	
	public TicketViewPK(String idApplicazione, String idPortale, String codiceIdentificativo, Timestamp dataCreazione, String attributo) {
		this.idApplicazione = idApplicazione;
		this.idPortale = idPortale;
		this.codiceIdentificativo = codiceIdentificativo;
		this.dataCreazione = dataCreazione;
		this.attributo = attributo;
	}

	public String getIdApplicazione() {
		return idApplicazione;
	}

	public void setIdApplicazione(String idApplicazione) {
		this.idApplicazione = idApplicazione;
	}

	public String getIdPortale() {
		return idPortale;
	}

	public void setIdPortale(String idPortale) {
		this.idPortale = idPortale;
	}

	public String getCodiceIdentificativo() {
		return codiceIdentificativo;
	}

	public void setCodiceIdentificativo(String codiceIdentificativo) {
		this.codiceIdentificativo = codiceIdentificativo;
	}

	public Timestamp getDataCreazione() {
		return dataCreazione;
	}

	public void setDataCreazione(Timestamp dataCreazione) {
		this.dataCreazione = dataCreazione;
	}

	public String getAttributo() {
		return attributo;
	}

	public void setAttributo(String attributo) {
		this.attributo = attributo;
	}
    
	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	TicketViewPK ticketPK = (TicketViewPK) object;
    	return 
			Objects.equals(this.idApplicazione, ticketPK.idApplicazione) && 
			Objects.equals(this.idPortale, ticketPK.idPortale) && 
			Objects.equals(this.codiceIdentificativo, ticketPK.codiceIdentificativo) && 
			Objects.equals(this.dataCreazione, ticketPK.dataCreazione) && 
			Objects.equals(this.attributo, ticketPK.attributo);
    }

	@Override
	public int hashCode() {
		return Objects.hash(
			this.idApplicazione, 
			this.idPortale, 
			this.codiceIdentificativo, 
			this.dataCreazione, 
			this.attributo);
	}
}