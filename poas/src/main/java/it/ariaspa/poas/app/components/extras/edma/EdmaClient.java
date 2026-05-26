package it.ariaspa.poas.app.components.extras.edma;

import java.io.File;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Vector;

import org.apache.commons.collections.CollectionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import it.ariaspa.poas.app.generals.constants.EdmaConstants;
import it.lispa.edma.documenti.po.DocumentoFile;
import it.lispa.edma.erato.po.Attributo;
import it.lispa.edma.erato.po.AttributoRecord;
import it.lispa.edma.erato.po.AttributoValore;
import it.lispa.edma.erato.po.Metaattributo;
import it.lispa.edma.erato.po.Metadocumento;
import it.lispa.edma.mercurioNew.dto.ParametriAccessoProtocollo;
import it.lispa.edma.pandora.po.FileCM;
import it.lispa.edma.penelope.po.EntitaCompetente;
import it.lispa.edma.penelope.po.Persona;
import it.lispa.edma.telemaco.po.IndirizzoPostale;
import it.lispa.edma.telemaco.po.MittenteEsterno;
import it.lispa.rsi3.client.Http;

public class EdmaClient {
	private Logger logger = LogManager.getLogger(getClass().getName());

	private String codiceMetaDocumento;
	
	public EdmaClient(String _httpHost, int _httpPort, String _httpBasePath, String _httpUserid, String _httpPassword, String _codiceMetaDocumento) throws Exception {
		Http.setBase(_httpHost, _httpPort, _httpBasePath);
		Http.setCredentials(_httpUserid, _httpPassword);
		
		Persona persona = (Persona) new Http(EdmaConstants.HTTP_PERSONA, EdmaConstants.FUNCTION_LOGIN).service();
		logger.info("Assegnata A: " + persona.getAssegnataA().getCodice());
		
		this.codiceMetaDocumento = _codiceMetaDocumento;
	}
	
	public Integer creaDocumentoFile(String oggetto, File file) throws Exception {
		return creaDocumentoFile(oggetto, file, null);
	}
	
	@SuppressWarnings("unchecked")
	public Integer creaDocumentoFile(String oggetto, File file, Hashtable<String, String> attributi) throws Exception {
		Metadocumento metaDocumento = (Metadocumento) new Http(EdmaConstants.HTTP_META_DOCUMENTO, EdmaConstants.FUNCTION_CARICA_METADOCUMENTO).service(codiceMetaDocumento);
		
		FileCM fileCM = new FileCM();
		fileCM.setNome(file.getName());
		fileCM.setTipo(new Integer(2));
		fileCM.setFile(file);
		
		DocumentoFile documento = (DocumentoFile) new Http(EdmaConstants.HTTP_DOCUMENTO_FILE, EdmaConstants.FUNCTION_NUOVO_DOCUMENTO).service(metaDocumento);
		documento.setMetadocumento(metaDocumento);
		documento.setOggetto(oggetto);
		documento.setFileCM(fileCM);
		
		List<Attributo> listAttributi = (List<Attributo>) documento.getExtra("attributi");
		if (!CollectionUtils.isEmpty(listAttributi)) {
			Iterator<Attributo> itAttributi = listAttributi.iterator();
			while (itAttributi.hasNext()) {
				Attributo attributo = itAttributi.next();
				String codiceAttributo = attributo.getMetaattributo().getCodice();
				
				if (Objects.nonNull(attributi) && attributi.keySet().contains(codiceAttributo)) {
					AttributoValore attributoValore = new AttributoValore();
					attributoValore.setValore(attributi.get(codiceAttributo));
					
					AttributoRecord attributoRecord = new AttributoRecord();
					attributoRecord.putValore(Metaattributo.CHIAVE_CODICE, attributoValore);
					
					attributo.addRecord(attributoRecord);
				}
				
				documento.setAttributi(listAttributi);
			}
		}

		documento = (DocumentoFile) new Http(EdmaConstants.HTTP_DOCUMENTO_FILE, EdmaConstants.FUNCTION_CREA_DOCUMENTO).service(documento);
		return documento.getId();
	}

	public FileCM getDocumentoFile(Integer documentId) throws Exception {
		DocumentoFile documento = (DocumentoFile)(new Http(EdmaConstants.HTTP_DOCUMENTO_FILE, documentId.intValue(), EdmaConstants.FUNCTION_CARICA_DOCUMENTO)).service();
		return documento.getFileCM();
	}
	
	public void eliminaDocumentoFile(Integer documentId)  throws Exception {
		new Http(EdmaConstants.HTTP_DOCUMENTO_FILE, documentId.intValue(), EdmaConstants.FUNCTION_ELIMINA_DOCUMENTO).service();
	}
	
	public DocumentoFile protocollaDocumentoFile(Integer documentId, MittenteProtocollo mittente, String oggettoDocumento, Vector<Object[]> destinatari, Boolean isRiservato) throws Exception {
		DocumentoFile documento = (DocumentoFile) (new Http(EdmaConstants.HTTP_DOCUMENTO_FILE, documentId.intValue(), EdmaConstants.FUNCTION_CARICA_DOCUMENTO)).service();
		
		MittenteEsterno mittenteEsterno = new MittenteEsterno();
		mittenteEsterno.setDescrizione(mittente.getMittenteDesc());
		mittenteEsterno.setManuale(Boolean.TRUE);
		
		if (mittente.getMittenteIndirizzo()) {
			IndirizzoPostale indirizzo = new IndirizzoPostale();
			indirizzo.setCap(mittente.getMittenteIndirizzoPostaleCap());
			indirizzo.setIndirizzo(mittente.getMittenteIndirizzoPostaleVia());
			indirizzo.setProvincia(mittente.getMittenteIndirizzoPostaleProvincia());
			indirizzo.setComune(mittente.getMittenteIndirizzoPostaleComune());
			indirizzo.setCitta(mittente.getMittenteIndirizzoPostaleCitta());
			indirizzo.setRegione(mittente.getMittenteIndirizzoPostaleRegione());
			
			mittenteEsterno.setIndirizzoPostale(indirizzo);
		}
		
		ParametriAccessoProtocollo parametriAccessoProtocollo = new ParametriAccessoProtocollo();
		parametriAccessoProtocollo.getSchedaProtocollo().addMittente(mittenteEsterno);
		parametriAccessoProtocollo.getSchedaProtocollo().setDataDocumento(documento.getDataCreazione());
		parametriAccessoProtocollo.setTesto(oggettoDocumento);
		
		if (Objects.nonNull(destinatari)) {
			Iterator<Object[]> itDestinatari = destinatari.iterator();
			while (itDestinatari.hasNext()) {
				Object[] destinatario = itDestinatari.next();
				logger.info("Destinatario: " + destinatario[0] + " - " + destinatario[1]);
				
				EntitaCompetente entitaCompetente = (EntitaCompetente) new Http(EdmaConstants.HTTP_ENTITA_COMPETENTE, EdmaConstants.FUNCTION_FIND_ENTITA_BY_CODICE).service((String) destinatario[0]);
				logger.info("Entita Competente: " + entitaCompetente);
				
				parametriAccessoProtocollo.addDestinatario(entitaCompetente, (Boolean) destinatario[1]);
			}
		}
		
		if (Integer.valueOf(documento.getFigli().size()) != null) {
			parametriAccessoProtocollo.getSchedaProtocollo().setNumeroAllegati(Integer.valueOf(documento.getFigli().size()).toString());
		}
		
		return (DocumentoFile) new Http(EdmaConstants.HTTP_DOCUMENTO_FILE, documento.getId().intValue(), EdmaConstants.FUNCTION_PROTOCOLLA).service(parametriAccessoProtocollo);
	}
}