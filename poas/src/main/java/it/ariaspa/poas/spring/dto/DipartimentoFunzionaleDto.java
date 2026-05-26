package it.ariaspa.poas.spring.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonManagedReference;

public class DipartimentoFunzionaleDto implements Serializable {
	private static final long serialVersionUID = -1266604365489620297L;

	private String codiceFilter;
	private String descrizioneFilter;
	private String keyDirezioneFilter;
	private String keyAzioneFilter;
	private String dataModificaDaFilter;
	private String dataModificaAFilter;
	private String key;
	private PianoOrganizzativoDto pianoOrganizzativo = new PianoOrganizzativoDto();
	private DipartimentoFunzionaleSourceDto dipartimentoFunzionaleSource = new DipartimentoFunzionaleSourceDto();
	private String codice;
	private String descrizione;
	private String descrizioneEstesa;
	private String progressivo;
	private CategoriaDto categoria;
	private DirezioneDto direzione;
	private AzioneDto azione;
	private String competenza;
	private String nota;
	private String dataAttuazione;
	private String flagApprovazioneDataAttuazione;
	private String dataTermine;
	private String flagApprovazioneDataTermine;
	private Timestamp dataModifica;
	private String utenteModifica;
	private Timestamp dataInserimento;
	private String utenteInserimento;
	private List<DipartimentoFunzionaleEnteDto> dipartimentoFunzionaleEnti = new ArrayList<>();
	@JsonManagedReference
	private List<DipartimentoFunzionaleUnitaOrganizzativaDto> dipartimentoFunzionaleUnitaOrganizzative = new ArrayList<>();
	@JsonManagedReference
	private List<DipartimentoFunzionaleFunzioneDto> dipartimentoFunzionaleFunzioni = new ArrayList<>();
	private String flagRiepilogoPianoOrganizzativoProposto;
	private String flagRiepilogoAccettazione;
	
	public String getCodiceFilter() {
		return codiceFilter;
	}

	public void setCodiceFilter(String codiceFilter) {
		this.codiceFilter = codiceFilter;
	}

	public String getDescrizioneFilter() {
		return descrizioneFilter;
	}

	public void setDescrizioneFilter(String descrizioneFilter) {
		this.descrizioneFilter = descrizioneFilter;
	}

	public String getKeyDirezioneFilter() {
		return keyDirezioneFilter;
	}

	public void setKeyDirezioneFilter(String keyDirezioneFilter) {
		this.keyDirezioneFilter = keyDirezioneFilter;
	}

	public String getKeyAzioneFilter() {
		return keyAzioneFilter;
	}

	public void setKeyAzioneFilter(String keyAzioneFilter) {
		this.keyAzioneFilter = keyAzioneFilter;
	}

	public String getDataModificaDaFilter() {
		return dataModificaDaFilter;
	}

	public void setDataModificaDaFilter(String dataModificaDaFilter) {
		this.dataModificaDaFilter = dataModificaDaFilter;
	}

	public String getDataModificaAFilter() {
		return dataModificaAFilter;
	}

	public void setDataModificaAFilter(String dataModificaAFilter) {
		this.dataModificaAFilter = dataModificaAFilter;
	}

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

	public DipartimentoFunzionaleSourceDto getDipartimentoFunzionaleSource() {
		return dipartimentoFunzionaleSource;
	}
	
	public void setDipartimentoFunzionaleSource(DipartimentoFunzionaleSourceDto dipartimentoFunzionaleSource) {
		this.dipartimentoFunzionaleSource = dipartimentoFunzionaleSource;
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
		this.descrizione = StringUtils.normalizeSpace(descrizione);
	}
	
	public String getDescrizioneEstesa() {
		return descrizioneEstesa;
	}
	
	public void setDescrizioneEstesa(String descrizioneEstesa) {
		this.descrizioneEstesa = descrizioneEstesa;
	}
	
	public String getProgressivo() {
		return progressivo;
	}

	public void setProgressivo(String progressivo) {
		this.progressivo = progressivo;
	}
	
	public CategoriaDto getCategoria() {
		return categoria;
	}
	
	public void setCategoria(CategoriaDto categoria) {
		this.categoria = categoria;
	}
	
	public DirezioneDto getDirezione() {
		return direzione;
	}
	
	public void setDirezione(DirezioneDto direzione) {
		this.direzione = direzione;
	}

	public AzioneDto getAzione() {
		return azione;
	}

	public void setAzione(AzioneDto azione) {
		this.azione = azione;
	}

	public String getCompetenza() {
		return competenza;
	}

	public void setCompetenza(String competenza) {
		this.competenza = competenza;
	}

	public String getNota() {
		return nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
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
	
	public List<DipartimentoFunzionaleEnteDto> getDipartimentoFunzionaleEnti() {
		return dipartimentoFunzionaleEnti;
	}
	
	public void setDipartimentoFunzionaleEnti(List<DipartimentoFunzionaleEnteDto> dipartimentoFunzionaleEnti) {
		this.dipartimentoFunzionaleEnti = dipartimentoFunzionaleEnti;
	}
	
	public List<DipartimentoFunzionaleUnitaOrganizzativaDto> getDipartimentoFunzionaleUnitaOrganizzative() {
		return dipartimentoFunzionaleUnitaOrganizzative;
	}

	public void setDipartimentoFunzionaleUnitaOrganizzative(List<DipartimentoFunzionaleUnitaOrganizzativaDto> dipartimentoFunzionaleUnitaOrganizzative) {
		this.dipartimentoFunzionaleUnitaOrganizzative = dipartimentoFunzionaleUnitaOrganizzative;
	}
	
	public List<DipartimentoFunzionaleFunzioneDto> getDipartimentoFunzionaleFunzioni() {
		return dipartimentoFunzionaleFunzioni;
	}
	
	public void setDipartimentoFunzionaleFunzioni(List<DipartimentoFunzionaleFunzioneDto> dipartimentoFunzionaleFunzioni) {
		this.dipartimentoFunzionaleFunzioni = dipartimentoFunzionaleFunzioni;
	}
	
	public String getFlagRiepilogoPianoOrganizzativoProposto() {
		return flagRiepilogoPianoOrganizzativoProposto;
	}
	
	public void setFlagRiepilogoPianoOrganizzativoProposto(String flagRiepilogoPianoOrganizzativoProposto) {
		this.flagRiepilogoPianoOrganizzativoProposto = flagRiepilogoPianoOrganizzativoProposto;
	}
	
	public String getFlagRiepilogoAccettazione() {
		return flagRiepilogoAccettazione;
	}
	
	public void setFlagRiepilogoAccettazione(String flagRiepilogoAccettazione) {
		this.flagRiepilogoAccettazione = flagRiepilogoAccettazione;
	}
}