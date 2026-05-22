<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="flagEnteDisabled"><tiles:getAsString name="flag-ente-disabled" ignore="true" /></c:set>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<span class="h2">${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}</span>
	</div>
</div>

<hr/>

<form:form action="${ATTRIBUTE_CURRENT_URI_PAGE}" method="post" role="form">
	<div class="row">
		<c:if test="${not fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
			<div class="col-xs-12 col-sm-12 col-md-4 col-lg-4">
				<div class="form-group">
					<select name="keyEnteGlobale" ${flagEnteDisabled eq 'Y' ? "disabled" : ""} class="form-control">
						<option value="" ${empty ATTRIBUTE_CURRENT_ENTE.key ? "selected" : ""}>Seleziona un ente...</option>
						<c:forEach items="${ATTRIBUTE_GLOBAL_ENTI}" var="ente">
							<option value="${ente.key}" ${ente.key eq ATTRIBUTE_CURRENT_ENTE.key ? "selected" : ""}>
								${ente.descrizioneEstesa}
							</option>
						</c:forEach>
					</select>
				</div>
			</div>
		</c:if>
			
		<div class='col-xs-12 col-sm-12 ${not fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) ? "col-md-8 col-lg-8" : "col-md-12 col-lg-12"}'>
			<div class="form-group">
				<select name="keyRilevazioneGlobale" ${flagEnteDisabled eq 'Y' ? "disabled" : ""} class="form-control">
					<option value="" ${empty ATTRIBUTE_CURRENT_RILEVAZIONE.key ? "selected" : ""}>Seleziona una rilevazione...</option>
					<c:forEach items="${ATTRIBUTE_GLOBAL_RILEVAZIONI}" var="rilevazionePianoOrganizzativo">
						<option value="${rilevazionePianoOrganizzativo.key}" ${rilevazionePianoOrganizzativo.key eq ATTRIBUTE_CURRENT_RILEVAZIONE.key ? "selected" : ""}>
							Periodo: ${rilevazionePianoOrganizzativo.pianoOrganizzativo.tempo.descrizione} - 
							Versione: ${rilevazionePianoOrganizzativo.pianoOrganizzativo.versione.descrizione}<c:if test="${rilevazionePianoOrganizzativo.pianoOrganizzativo.isSimplified eq 'Y'}">_S</c:if> - 
							Stato: ${rilevazionePianoOrganizzativo.pianoOrganizzativo.stato.descrizione} - 
							Data Rilevazione: ${rilevazionePianoOrganizzativo.rilevazione.dataRilevazione}
						</option>
					</c:forEach>
				</select>
			</div>
		</div>
	</div>
</form:form>

<c:choose>
	<c:when test="${not empty ATTRIBUTE_CURRENT_RILEVAZIONE}">
		<table class="table table-bordered table-riepilogo">
			<tbody>
				<tr>
					<td colspan="4">
						<strong>Riepilogo Rilevazione</strong>
						<strong>
							Ente:&nbsp;<c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.ente.descrizioneEstesa}" />
							<c:if test="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.ente.dataFineValidita.getTime() lt ATTRIBUTE_CURRENT_DATE}">
								<font class="text-custom-2">(CHIUSO in data <fmt:formatDate value="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.ente.dataFineValidita}" pattern="dd/MM/yyyy" />)</font>
							</c:if>
						</strong>
					</td>
				</tr>
				<tr>
					<td>Periodo:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.tempo.descrizione}" /></strong></td>
					<td>Versione:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.versione.descrizione}" /><c:if test="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.isSimplified eq 'Y'}">_S</c:if></strong></td>
					<td colspan="2">
						<c:choose>
							<c:when test="${fn:contains(ConfigConstants.CONFIG_STATI_APPROVATI, ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.stato.config.codice)}">
								Stato:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.stato.descrizione}" /></strong>
								in data&nbsp;<strong><fmt:formatDate value="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.dataApprovazione}" pattern="dd/MM/yyyy" /></strong>
							</c:when>
							<c:otherwise>
								Stato:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.stato.descrizione}" /></strong>
							</c:otherwise>
						</c:choose>
					</td>
				</tr>
				<tr>
					<td>Rilevazione:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.rilevazione.descrizione}" /></strong></td>
					<td>
						Data Rilevazione:&nbsp;
						<strong><c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.rilevazione.dataRilevazione}" /></strong>
					</td>
					<td>Data Scadenza:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.dataScadenza}" /></strong></td>
					<td>Stato Rilevazione:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_RILEVAZIONE.statoRilevazione.descrizione}" /></strong></td>
				</tr>
			</tbody>
		</table>
	</c:when>
	<c:otherwise>
		<div class="jumbotron">
			<h3 class="text-center">Nessuna rilevazione disponibile.</h3>
		</div>
	</c:otherwise>
</c:choose>