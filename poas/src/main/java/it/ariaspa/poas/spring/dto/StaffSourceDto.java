package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.util.Date;

public class StaffSourceDto implements Serializable {
	private static final long serialVersionUID = -5808397167349900153L;

	private String codice;
	private String descrizione;
	private String descrizioneEstesa;
	private DirezioneDto direzione;
	private TipologiaEnteDto tipologiaEnte;
	private CategoriaDto categoria;
	private Date dataInizioValidita;
	private Date dataFineValidita;
	
	public String getCodice() {
		return codice;
	}

	public void setCodice(String codice) {
		this.codice = codice;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	
	public String getDescrizioneEstesa() {
		return descrizioneEstesa;
	}
	
	public void setDescrizioneEstesa(String descrizioneEstesa) {
		this.descrizioneEstesa = descrizioneEstesa;
	}
	
	public DirezioneDto getDirezione() {
		return direzione;
	}
	
	public void setDirezione(DirezioneDto direzione) {
		this.direzione = direzione;
	}
	
	public TipologiaEnteDto getTipologiaEnte() {
		return tipologiaEnte;
	}
	
	public void setTipologiaEnte(TipologiaEnteDto tipologiaEnte) {
		this.tipologiaEnte = tipologiaEnte;
	}
	
	public CategoriaDto getCategoria() {
		return categoria;
	}
	
	public void setCategoria(CategoriaDto categoria) {
		this.categoria = categoria;
	}
	
	public Date getDataInizioValidita() {
		return dataInizioValidita;
	}

	public void setDataInizioValidita(Date dataInizioValidita) {
		this.dataInizioValidita = dataInizioValidita;
	}

	public Date getDataFineValidita() {
		return dataFineValidita;
	}

	public void setDataFineValidita(Date dataFineValidita) {
		this.dataFineValidita = dataFineValidita;
	}
}