package it.ariaspa.poas.model.entities;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Embeddable
public class PianoOrganizzativoDocumentoPK implements Serializable {
	private static final long serialVersionUID = 7910318987078627475L;

	@Column(name="PD_KEY", insertable=true, updatable=false)
	private String key;
	
	@ManyToOne
	@JoinColumn(name="PD_POAS_KEY", referencedColumnName="POAS_KEY", insertable=true, updatable=false)
	private PianoOrganizzativo pianoOrganizzativo;
	
	@ManyToOne
	@JoinColumn(name="PD_DOCUMENTO_KEY", referencedColumnName="DOCUMENTO_KEY", insertable=true, updatable=false)
	private Documento documento;
	
	public PianoOrganizzativoDocumentoPK() {}
	
    public PianoOrganizzativoDocumentoPK(PianoOrganizzativo pianoOrganizzativo, Documento documento) {
    	this.pianoOrganizzativo = pianoOrganizzativo;
    	this.documento = documento;
    }
    
    public String getKey() {
		return key;
	}
    
    public void setKey(String key) {
		this.key = key;
	}
    
    public PianoOrganizzativo getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}
    
    public void setPianoOrganizzativo(PianoOrganizzativo pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
    
    public Documento getDocumento() {
		return documento;
	}
    
    public void setDocumento(Documento documento) {
		this.documento = documento;
	}
    
	@Override
    public boolean equals(Object object) {
    	if (this == object) return true;
    	if (Objects.isNull(object) || this.getClass() != object.getClass()) return false;
    	
    	PianoOrganizzativoDocumentoPK pianoOrganizzativoDocumentoPK = (PianoOrganizzativoDocumentoPK) object;
    	return 
    		Objects.equals(this.pianoOrganizzativo, pianoOrganizzativoDocumentoPK.pianoOrganizzativo) &&
    		Objects.equals(this.documento, pianoOrganizzativoDocumentoPK.documento);
    }

	@Override
	public int hashCode() {
		return Objects.hash(this.pianoOrganizzativo, this.documento);
	}
}