package it.ariaspa.poas.app.generals.comparators;

import java.util.Comparator;

import it.ariaspa.poas.model.entities.PianoOrganizzativoDocumento;

public class PianoOrganizzativoDocumentoComparator implements Comparator<PianoOrganizzativoDocumento> {
	@Override
	public int compare(PianoOrganizzativoDocumento o1, PianoOrganizzativoDocumento o2) {
		if (o1.getDocumento().getTipologiaDocumento().getOrdine().equals(o2.getDocumento().getTipologiaDocumento().getOrdine())) {
			return o1.getDocumento().getDescrizione().compareTo(o2.getDocumento().getDescrizione());
		} else {
			return o1.getDocumento().getTipologiaDocumento().getOrdine().compareTo(o2.getDocumento().getTipologiaDocumento().getOrdine());
		} 
	}
}