package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="PS_AZIONE_LIV1_T")
public class AzioneLivello1 implements Serializable {
	private static final long serialVersionUID = -3718338269243177859L;

	@Id
	@Column(name="ALIV1_KEY", insertable=true, updatable=false)
	private String key;

	@ManyToOne(optional=false)
	@JoinColumn(name="ALIV1_AZIONE_KEY", referencedColumnName="AZIONE_KEY", insertable=true, updatable=false)
	private Azione azione;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="ALIV1_CATEGORIA_KEY", referencedColumnName="CATEGORIA_KEY", insertable=true, updatable=false)
	private Categoria categoria;
	
	@Column(name="ALIV1_DATA_MOD", insertable=false, updatable=true)
	private Timestamp dataModifica;
	
	@Column(name="ALIV1_USER_MOD", insertable=false, updatable=true)
	private String utenteModifica;
	
	@Column(name="ALIV1_DATA_INS", insertable=true, updatable=false)
	private Timestamp dataInserimento;
	
	@Column(name="ALIV1_USER_INS", insertable=true, updatable=false)
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public Azione getAzione() {
		return azione;
	}
	
	public void setAzione(Azione azione) {
		this.azione = azione;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}
	
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
	
	public Timestamp getDataModifica() {
		return dataModifica;
	}
	
	public void setDataModifica(Timestamp dataModifica) {
		this.dataModifica = dataModifica;
	}
	
	public String getUtenteModifica() {
		return utenteModifica;
	}
	
	public void setUtenteModifica(String utenteModifica) {
		this.utenteModifica = utenteModifica;
	}
	
	public Timestamp getDataInserimento() {
		return dataInserimento;
	}
	
	public void setDataInserimento(Timestamp dataInserimento) {
		this.dataInserimento = dataInserimento;
	}
	
	public String getUtenteInserimento() {
		return utenteInserimento;
	}
	
	public void setUtenteInserimento(String utenteInserimento) {
		this.utenteInserimento = utenteInserimento;
	}
}