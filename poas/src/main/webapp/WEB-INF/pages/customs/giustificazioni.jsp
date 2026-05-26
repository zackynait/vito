<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:set var="jsCustom"><tiles:getAsString name="js-custom" ignore="true" /></c:set>
<script type="text/javascript" src='<spring:url value="${jsCustom}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>

<tiles:insertAttribute name="body" />

<c:if test="${not empty ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO}">
	<form:form name="exportGiustificazioniForm" action="#" method="post" role="form" modelAttribute="attribute">
	</form:form>
	
	<form:form name="giustificazioniForm" action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_GIUSTIFICAZIONI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}/${attribute.uuidControllo}" method="post" role="form" modelAttribute="attribute">
		<form:hidden path="key" />
		<input type="hidden" name="operation" value="" />
		
		<div class="row">
			<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
				<div class="panel-group" id="accordion-filters" role="tablist">
					<div class="panel panel-default">
						<a data-toggle="collapse" data-parent="#accordion-filters" href='#filters' class="collapsed" aria-expanded="false">
							<div class="panel-heading panel-heading-dark" role="tab">
								<div class="panel-title">
									<strong>Filtri di Ricerca</strong>
								</div>
							</div>
						</a>
						<div id="filters" class="panel-collapse collapse" role="tabpanel" aria-expanded="false">
							<div class="panel-body">
								<div class="row">
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<div class="form-group">
											<label for="codiceControlloFilter">Codice:</label>
											<form:input path="codiceControlloFilter" autocomplete="off" cssClass="form-control" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
										<div class="form-group">
											<label for="descrizioneControlloFilter">Descrizione:</label>
											<form:input path="descrizioneControlloFilter" autocomplete="off" cssClass="form-control" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<div class="form-group text-right">
											<label class="control-label col-xs-12 col-sm-12 col-md-12 col-lg-12">&nbsp;</label>
											<form:button name="filtra" class="btn btn-primary btn-md">Filtra</form:button>
											<form:button name="pulisci" class="btn btn-default btn-md">Pulisci</form:button>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	
		<div class="row">
			<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
				<div class="panel panel-default panel-with-table">
					<div class="panel-heading"><strong>Giustificazioni - Elenco</strong></div>
					<div class="panel-body">
						<div class="table-responsive">
							<table class="table table-bordered table-striped">
								<thead class="header-color">
									<tr>
										<th>Codice</th>
										<th>Descrizione</th>
										<th>Errore</th>
										<th class="text-center">Azioni</th>
									</tr>
								</thead>
								<tbody>
									<c:choose>
										<c:when test="${empty giustificazioni}">
											<tr><td class="text-center" colspan="5">Nessun giustificazione trovata.</td></tr>
										</c:when>
										<c:otherwise>
											<c:forEach var="giustificazione" items="${giustificazioni}">
												<tr data-uuid-controllo="${attribute.uuidControllo}" data-giustificazione-key="${giustificazione.key}">
													<td class="text-nowrap">
														<c:out value="${giustificazione.controllo.codice}" />
													</td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="${giustificazione.controllo.descrizione}">
															${fn:length(giustificazione.controllo.descrizione) gt 50 ? fn:substring(giustificazione.controllo.descrizione, 0, 50).concat('...') : giustificazione.controllo.descrizione}
														</span>
													</td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="${giustificazione.messaggio}">
															${fn:length(giustificazione.messaggio) gt 60 ? fn:substring(giustificazione.messaggio, 0, 60).concat('...') : giustificazione.messaggio}
														</span>
													</td>
													<td class="text-nowrap text-center w50p">
														<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_GIUSTIFICAZIONI}${SpringConstants.REQUEST_MAPPING_LOAD}/${attribute.uuidControllo}" id="mostra" data-flag-disabled='${(fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) or ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC eq ConfigConstants.CONFIG_CODICE_TIPO_RUOLO_ADMIN_SISTEMA) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and attribute.uuidControllo eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ultimoMonitoraggioControllo.ultimoCodiceProcesso and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ultimoMonitoraggioControllo.flagUltimoControllo eq "Y" and not fn:contains([1, 2], ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ultimoMonitoraggioControllo.statoControllo.priorita) ? "N" : "Y"}' data-toggle="tooltip" title="Mostra Giustificazione"><span class='fa-regular fa-message ${not empty giustificazione.descrizioneGiustificazione ? "fa-blink-active" : ""}'></span></a>
													</td>
												</tr>
											</c:forEach>
										</c:otherwise>
									</c:choose>
								</tbody>
							</table>
						</div>
						
						<tiles:insertAttribute name="pagination" />
					</div>
				</div>
				
				<div id="well-buttons" class="well well-transparent well-sm">
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_CONTROLLI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" class="btn btn-default btn-lg" role="button">Indietro</a>
					<span class="pull-right">
						<div class="btn-group dropup">
							<button type="button" class="btn btn-default btn-lg">Funzioni</button>
							<button type="button" class="btn btn-default btn-lg dropdown-toggle" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
								<span class="caret"></span>
								<span class="sr-only">Toggle Dropdown</span>
							</button>
							<ul class="dropdown-menu pull-right">
								<li><a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_GIUSTIFICAZIONI}${SpringConstants.REQUEST_MAPPING_EXPORT}/PDF/${attribute.uuidControllo}" id="export">Esporta in PDF</a></li>
								<li><a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_GIUSTIFICAZIONI}${SpringConstants.REQUEST_MAPPING_EXPORT}/XLSX/${attribute.uuidControllo}" id="export">Esporta in Excel</a></li>
							</ul>
						</div>
						
						<c:if test="${(fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) or ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC eq ConfigConstants.CONFIG_CODICE_TIPO_RUOLO_ADMIN_SISTEMA) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and attribute.uuidControllo eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ultimoMonitoraggioControllo.ultimoCodiceProcesso and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ultimoMonitoraggioControllo.flagUltimoControllo eq 'Y' and not fn:contains([1, 2], ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ultimoMonitoraggioControllo.statoControllo.priorita)}">
							&nbsp;&nbsp;<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_GIUSTIFICAZIONI}${SpringConstants.REQUEST_MAPPING_MANAGE}/${attribute.uuidControllo}" id="conferma" class="btn btn-primary btn-lg" role="button">Conferma</a>
						</c:if>
					</span>
				</div>
			</div>
		</div>
	</form:form>
</c:if>