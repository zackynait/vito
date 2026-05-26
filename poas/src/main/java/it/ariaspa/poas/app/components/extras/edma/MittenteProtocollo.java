package it.ariaspa.poas.app.components.extras.edma;

public class MittenteProtocollo {
	private String mittenteDesc = null;
	private Boolean mittenteIndirizzo = null;
	private String mittenteIndirizzoPostaleCap = null;
	private String mittenteIndirizzoPostaleVia = null;
	private String mittenteIndirizzoPostaleProvincia = null;
	private String mittenteIndirizzoPostaleComune = null;
	private String mittenteIndirizzoPostaleCitta = null;
	private String mittenteIndirizzoPostaleRegione = null;

	public MittenteProtocollo (
			String mittenteDesc, 
			String mittenteIndirizzoPostaleCap,
			String mittenteIndirizzoPostaleVia,
			String mittenteIndirizzoPostaleProvincia,
			String mittenteIndirizzoPostaleComune,
			String mittenteIndirizzoPostaleCitta,
			String mittenteIndirizzoPostaleRegione) {
		this.mittenteDesc = mittenteDesc;
		this.mittenteIndirizzo = Boolean.TRUE;
		this.mittenteIndirizzoPostaleCap = mittenteIndirizzoPostaleCap;
		this.mittenteIndirizzoPostaleVia = mittenteIndirizzoPostaleVia;
		this.mittenteIndirizzoPostaleProvincia = mittenteIndirizzoPostaleProvincia;
		this.mittenteIndirizzoPostaleComune = mittenteIndirizzoPostaleComune;
		this.mittenteIndirizzoPostaleCitta = mittenteIndirizzoPostaleCitta;
		this.mittenteIndirizzoPostaleRegione = mittenteIndirizzoPostaleRegione;
	}

	public MittenteProtocollo (String mittenteDesc) {
		this.mittenteDesc = mittenteDesc;
		this.mittenteIndirizzo = Boolean.FALSE;
	}

	public String getMittenteDesc() {
		return mittenteDesc;
	}

	public Boolean getMittenteIndirizzo() {
		return mittenteIndirizzo;
	}

	public String getMittenteIndirizzoPostaleCap() {
		return mittenteIndirizzoPostaleCap;
	}

	public String getMittenteIndirizzoPostaleVia() {
		return mittenteIndirizzoPostaleVia;
	}

	public String getMittenteIndirizzoPostaleProvincia() {
		return mittenteIndirizzoPostaleProvincia;
	}

	public String getMittenteIndirizzoPostaleComune() {
		return mittenteIndirizzoPostaleComune;
	}

	public String getMittenteIndirizzoPostaleCitta() {
		return mittenteIndirizzoPostaleCitta;
	}

	public String getMittenteIndirizzoPostaleRegione() {
		return mittenteIndirizzoPostaleRegione;
	}
}