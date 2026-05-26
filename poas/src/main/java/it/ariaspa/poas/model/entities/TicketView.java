package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.Immutable;

@Immutable
@Entity
@Table(name="PS_TICKET_V")
public class TicketView implements Serializable {
	private static final long serialVersionUID = 7304584460740446844L;

	@EmbeddedId
    private TicketViewPK ticketViewPK = new TicketViewPK();
	
	@Column(name="TICKET_VALORE")
	private String valore;

	public TicketViewPK getTicketViewPK() {
		return ticketViewPK;
	}
	
	public void setTicketViewPK(TicketViewPK ticketViewPK) {
		this.ticketViewPK = ticketViewPK;
	}
	
	@Transient
	public String getIdApplicazione() {
		return getTicketViewPK().getIdApplicazione();
	}

	public void setIdApplicazione(String idApplicazione) {
		getTicketViewPK().setIdApplicazione(idApplicazione);
	}

	@Transient
	public String getIdPortale() {
		return getTicketViewPK().getIdPortale();
	}

	public void setIdPortale(String idPortale) {
		getTicketViewPK().setIdPortale(idPortale);
	}

	@Transient
	public String getCodiceIdentificativo() {
		return getTicketViewPK().getCodiceIdentificativo();
	}

	public void setCodiceIdentificativo(String codiceIdentificativo) {
		getTicketViewPK().setCodiceIdentificativo(codiceIdentificativo);
	}

	@Transient
	public Timestamp getDataCreazione() {
		return getTicketViewPK().getDataCreazione();
	}

	public void setDataCreazione(Timestamp dataCreazione) {
		this.getTicketViewPK().setDataCreazione(dataCreazione);
	}

	@Transient
	public String getAttributo() {
		return getTicketViewPK().getAttributo();
	}

	public void setAttributo(String attributo) {
		getTicketViewPK().setAttributo(attributo);
	}

	public String getValore() {
		return valore;
	}

	public void setValore(String valore) {
		this.valore = valore;
	}
}