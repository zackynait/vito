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
				<select name="keyPianoOrganizzativoGlobale" ${flagEnteDisabled eq 'Y' ? "disabled" : ""} class="form-control">
					<option value="" ${empty ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.key ? "selected" : ""}>Seleziona un piano organizzativo...</option>
					<c:forEach items="${ATTRIBUTE_GLOBAL_PIANI_ORGANIZZATIVI}" var="pianoOrganizzativo">
						<option value="${pianoOrganizzativo.key}" ${pianoOrganizzativo.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.key ? "selected" : ""}>
							Periodo: ${pianoOrganizzativo.tempo.descrizione} - 
							Versione: ${pianoOrganizzativo.versione.descrizione}<c:if test="${pianoOrganizzativo.isSimplified eq 'Y'}">_S</c:if> - 
							Stato: ${pianoOrganizzativo.stato.descrizione}
						</option>
					</c:forEach>
				</select>
			</div>
		</div>
	</div>
</form:form>

<c:choose>
	<c:when test="${not empty ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO}">
		<table class="table table-bordered table-riepilogo">
			<tbody>
				<tr>
					<td colspan="4">
						<strong>Riepilogo Piano di Organizzazione</strong>
						<strong data-inizio-validita="<fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioValidita}" pattern="dd/MM/yyyy" />" data-fine-validita="<fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineValidita}" pattern="dd/MM/yyyy" />">
							Ente:&nbsp;<c:out value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.descrizioneEstesa}" />
							<c:if test="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() lt ATTRIBUTE_CURRENT_DATE}">
								<font class="text-custom-2">(CHIUSO in data <fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita}" pattern="dd/MM/yyyy" />)</font>
							</c:if>
						</strong>
					</td>
				</tr>
				<tr>
					<td>Periodo:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.tempo.descrizione}" /></strong></td>
					<td>Versione:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.versione.descrizione}" /><c:if test="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y'}">_S</c:if></strong></td>
					<td>
						<c:choose>
							<c:when test="${fn:contains(ConfigConstants.CONFIG_STATI_APPROVATI, ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice)}">
								Stato:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.descrizione}" /></strong>
								in data&nbsp;<strong><fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataApprovazione}" pattern="dd/MM/yyyy" /></strong>
							</c:when>
							<c:otherwise>
								Stato:&nbsp;<strong><c:out value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.descrizione}" /></strong>
							</c:otherwise>
						</c:choose>
					</td>
					<td>
						<c:choose>
							<c:when test="${not empty ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ultimaProtocollazione.codiceProcesso}">
								Ricevuta Protocol.:&nbsp;<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/ricevuta-protocollazione/${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ultimaProtocollazione.codiceProcesso}" data-toggle="tooltip" title="Scarica Ricevuta Protocollazione"><span class="far fa-file-pdf fa-white"></span></a>
							</c:when>
							<c:otherwise>
								Ricevuta Protocol.:&nbsp;-
							</c:otherwise>
						</c:choose>
					</td>
				</tr>
				<tr>
					<td>Inizio Protocol.:&nbsp;<strong><fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione}" pattern="dd/MM/yyyy" /></strong></td>
					<td>Fine Protocol.:&nbsp;<strong><fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione}" pattern="dd/MM/yyyy" /></strong></td>
					<td>Inizio Validit&agrave;:&nbsp;<strong><fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioValidita}" pattern="dd/MM/yyyy" /></strong></td>
					<td>
						<c:choose>
							<c:when test="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() lt ATTRIBUTE_CURRENT_DATE}">
								Fine Validit&agrave;:&nbsp;<strong class="text-line-through"><fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineValidita}" pattern="dd/MM/yyyy" /></strong>
								<strong class="text-custom-2"><fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita}" pattern="dd/MM/yyyy" /></strong>
							</c:when>
							<c:otherwise>
								Fine Validit&agrave;:&nbsp;<strong><fmt:formatDate value="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineValidita}" pattern="dd/MM/yyyy"/></strong>
							</c:otherwise>
						</c:choose>
					</td>
				</tr>
			</tbody>
		</table>
	</c:when>
	<c:otherwise>
		<div class="jumbotron">
			<h3 class="text-center">Nessun piano di organizzazione selezionato.</h3>
		</div>
	</c:otherwise>
</c:choose>