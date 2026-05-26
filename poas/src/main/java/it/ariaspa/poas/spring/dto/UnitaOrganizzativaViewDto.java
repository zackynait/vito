package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class UnitaOrganizzativaViewDto implements Serializable {
	private static final long serialVersionUID = -3954326469179138543L;

	private String key;
	private PianoOrganizzativoDto pianoOrganizzativo;
	private DipartimentoGestionaleDto dipartimentoGestionale;
	private PresidioSourceDto presidioSource;
	private UnitaOrganizzativaSourceDto unitaOrganizzativaSource;
	private String codice;
	private String descrizione;
	private String descrizioneEstesa;
	private String descrizioneAbbreviata;
	private String progressivo;
	private TipologiaStrutturaDto tipologiaStruttura;
	private IncaricoDto incarico;
	private String flagStaff;
	private AreaDto area;
	private String flagFunzione;
	private AzioneDto azione;
	private String dataAttuazione;
	private String flagApprovazioneDataAttuazione;
	private String dataTermine;
	private String flagApprovazioneDataTermine;
	private CategoriaDto categoria;
	private Integer numeroUnitaOrganizzativeLivello2;
	private Integer numeroFunzioni;
	private Integer numeroDipartimentiFunzionali;
	private Integer ordine;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public PianoOrganizzativoDto getPianoOrganizzativo() {
		return pianoOrganizzativo;
	}

	public void setPianoOrganizzativo(PianoOrganizzativoDto pianoOrganizzativo) {
		this.pianoOrganizzativo = pianoOrganizzativo;
	}
	
	public DipartimentoGestionaleDto getDipartimentoGestionale() {
		return dipartimentoGestionale;
	}
	
	public void setDipartimentoGestionale(DipartimentoGestionaleDto dipartimentoGestionale) {
		this.dipartimentoGestionale = dipartimentoGestionale;
	}
	
	public PresidioSourceDto getPresidioSource() {
		return presidioSource;
	}
	
	public void setPresidioSource(PresidioSourceDto presidioSource) {
		this.presidioSource = presidioSource;
	}
	
	public UnitaOrganizzativaSourceDto getUnitaOrganizzativaSource() {
		return unitaOrganizzativaSource;
	}
	
	public void setUnitaOrganizzativaSource(UnitaOrganizzativaSourceDto unitaOrganizzativaSource) {
		this.unitaOrganizzativaSource = unitaOrganizzativaSource;
	}
	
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
	
	public String getDescrizioneAbbreviata() {
		return descrizioneAbbreviata;
	}
	
	public void setDescrizioneAbbreviata(String descrizioneAbbreviata) {
		this.descrizioneAbbreviata = descrizioneAbbreviata;
	}

	public String getProgressivo() {
		return progressivo;
	}

	public void setProgressivo(String progressivo) {
		this.progressivo = progressivo;
	}

	public TipologiaStrutturaDto getTipologiaStruttura() {
		return tipologiaStruttura;
	}

	public void setTipologiaStruttura(TipologiaStrutturaDto tipologiaStruttura) {
		this.tipologiaStruttura = tipologiaStruttura;
	}
	
	public IncaricoDto getIncarico() {
		return incarico;
	}

	public void setIncarico(IncaricoDto incarico) {
		this.incarico = incarico;
	}
	
	public String getFlagStaff() {
		return flagStaff;
	}
	
	public void setFlagStaff(String flagStaff) {
		this.flagStaff = flagStaff;
	}
	
	public AreaDto getArea() {
		return area;
	}
	
	public void setArea(AreaDto area) {
		this.area = area;
	}
	
	public String getFlagFunzione() {
		return flagFunzione;
	}
	
	public void setFlagFunzione(String flagFunzione) {
		this.flagFunzione = flagFunzione;
	}
	
	public AzioneDto getAzione() {
		return azione;
	}

	public void setAzione(AzioneDto azione) {
		this.azione = azione;
	}

	public String getDataAttuazione() {
		return dataAttuazione;
	}

	public void setDataAttuazione(String dataAttuazione) {
		this.dataAttuazione = dataAttuazione;
	}
	
	public String getFlagApprovazioneDataAttuazione() {
		return flagApprovazioneDataAttuazione;
	}
	
	public void setFlagApprovazioneDataAttuazione(String flagApprovazioneDataAttuazione) {
		this.flagApprovazioneDataAttuazione = flagApprovazioneDataAttuazione;
	}

	public String getDataTermine() {
		return dataTermine;
	}

	public void setDataTermine(String dataTermine) {
		this.dataTermine = dataTermine;
	}

	public String getFlagApprovazioneDataTermine() {
		return flagApprovazioneDataTermine;
	}
	
	public void setFlagApprovazioneDataTermine(String flagApprovazioneDataTermine) {
		this.flagApprovazioneDataTermine = flagApprovazioneDataTermine;
	}
	
	public CategoriaDto getCategoria() {
		return categoria;
	}
	
	public void setCategoria(CategoriaDto categoria) {
		this.categoria = categoria;
	}
	
	public Integer getNumeroUnitaOrganizzativeLivello2() {
		return numeroUnitaOrganizzativeLivello2;
	}
	
	public void setNumeroUnitaOrganizzativeLivello2(Integer numeroUnitaOrganizzativeLivello2) {
		this.numeroUnitaOrganizzativeLivello2 = numeroUnitaOrganizzativeLivello2;
	}
	
	public Integer getNumeroFunzioni() {
		return numeroFunzioni;
	}
	
	public void setNumeroFunzioni(Integer numeroFunzioni) {
		this.numeroFunzioni = numeroFunzioni;
	}
	
	public Integer getNumeroDipartimentiFunzionali() {
		return numeroDipartimentiFunzionali;
	}
	
	public void setNumeroDipartimentiFunzionali(Integer numeroDipartimentiFunzionali) {
		this.numeroDipartimentiFunzionali = numeroDipartimentiFunzionali;
	}
	
	public Integer getOrdine() {
		return ordine;
	}
	
	public void setOrdine(Integer ordine) {
		this.ordine = ordine;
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