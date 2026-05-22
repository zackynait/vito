<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<span class="h2"><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /></span>
	</div>
</div>

<hr/>

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_CRONOLOGIA_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
										<label for="keyTempoFilter">Periodo:</label>
										<form:select path="keyTempoFilter" cssClass="form-control">
											<form:option value="">Seleziona un periodo...</form:option>
											<form:options items="${tempi}" itemValue="key" itemLabel="descrizione" />
										</form:select>
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
									<div class="form-group">
										<label for="keyVersioneFilter">Versione:</label>
										<form:select path="keyVersioneFilter" cssClass="form-control">
											<form:option value="">Seleziona una versione...</form:option>
											<form:options items="${versioni}" itemValue="key" itemLabel="descrizione" />
										</form:select>
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
									<div class="form-group">
										<label for="keyStatoFilter">Stato:</label>
										<form:select path="keyStatoFilter" cssClass="form-control">
											<form:option value="">Seleziona uno stato...</form:option>
											<form:options items="${stati}" itemValue="key" itemLabel="descrizione" />
										</form:select>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
									<div class="form-group">
										<label for="keyTipologiaEnteFilter">Tipologia Ente:</label>
										<form:select path="keyTipologiaEnteFilter" cssClass="form-control">
											<form:option value="">Seleziona una tipologia...</form:option>
											<form:options items="${tipologieEnti}" itemValue="key" itemLabel="descrizione" />
										</form:select>
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-4 col-lg-4">
									<div class="form-group">
										<label for="keyEnteFilter">Ente:</label>
										<form:select path="keyEnteFilter" cssClass="form-control">
											<form:option value="">Seleziona un ente...</form:option>
											<form:options items="${enti}" itemValue="key" itemLabel="descrizioneEstesa" />
										</form:select>
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-3 col-md-3">
									<div class="form-group">
										<label for="keyStatoControlloFilter">Stato Ente:</label>
										<form:select path="keyStatoControlloFilter" cssClass="form-control">
											<form:option value="">Seleziona uno stato...</form:option>
											<form:options items="${statiControlli}" itemValue="key" itemLabel="descrizione" />
										</form:select>
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2">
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
				<div class="panel-heading"><strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Elenco</strong></div>
				<div class="panel-body">
					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<thead class="header-color">
								<tr>
									<th>Periodo</th>
									<th>Versione</th>
									<th>Ente</th>
									<th class="text-center">Stato Ente</th>
									<th>Stato</th>
									<th class="text-center" colspan="5">Azioni</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty monitoraggioProtocolli}">
										<tr><td class="text-center" colspan="10">Nessun documento trovato.</td></tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="monitoraggioProtocollo" items="${monitoraggioProtocolli}">
											<tr data-piano-organizzativo-key="${monitoraggioProtocollo.pianoOrganizzativo.key}">
												<td class="text-nowrap"><c:out value="${monitoraggioProtocollo.pianoOrganizzativo.tempo.descrizione}" /></td>
												<td class="text-nowrap"><c:out value="${monitoraggioProtocollo.pianoOrganizzativo.versione.descrizione}" /><c:if test="${monitoraggioProtocollo.pianoOrganizzativo.isSimplified eq 'Y'}">_S</c:if></td>
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="${monitoraggioProtocollo.pianoOrganizzativo.ente.descrizioneEstesa}">
														${fn:length(monitoraggioProtocollo.pianoOrganizzativo.ente.descrizioneEstesa) gt 40 ? fn:substring(monitoraggioProtocollo.pianoOrganizzativo.ente.descrizioneEstesa, 0, 40).concat('...') : monitoraggioProtocollo.pianoOrganizzativo.ente.descrizioneEstesa}
													</span>
												</td>
												<td class="text-nowrap text-center">
													<c:choose>
														<c:when test="${not empty monitoraggioProtocollo.ultimoMonitoraggioControllo and monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_VALIDATO_ERRORI_LIEVI}">
															<span data-toggle="tooltip" title="<c:out value="${monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-yellow"></span>
														</c:when>
														<c:when test="${not empty monitoraggioProtocollo.ultimoMonitoraggioControllo and monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_VALIDATO}">
															<span data-toggle="tooltip" title="<c:out value="${monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-green"></span>
														</c:when>
														<c:when test="${not empty monitoraggioProtocollo.ultimoMonitoraggioControllo and monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_ERRORI_GRAVI}">
															<span data-toggle="tooltip" title="<c:out value="${monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-red"></span>
														</c:when>
														<c:when test="${not empty monitoraggioProtocollo.ultimoMonitoraggioControllo and monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_ERRORI_LIEVI}">
															<span data-toggle="tooltip" title="<c:out value="${monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-orange"></span>
														</c:when>
														<c:when test="${not empty monitoraggioProtocollo.ultimoMonitoraggioControllo and monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_VERSIONE_PRECEDENTE}">
															<span data-toggle="tooltip" title="<c:out value="${pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-burlywood"></span>
														</c:when>
														<c:otherwise>
															<span data-toggle="tooltip" title="NON CONTROLLATO" class="fas fa-circle"></span>
														</c:otherwise>
													</c:choose>
												</td>
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="${monitoraggioProtocollo.pianoOrganizzativo.stato.descrizione}">
														<c:out value="${fn:length(monitoraggioProtocollo.pianoOrganizzativo.stato.descrizione) gt 15 ? fn:substring(monitoraggioProtocollo.pianoOrganizzativo.stato.descrizione, 0, 15).concat('...') : monitoraggioProtocollo.pianoOrganizzativo.stato.descrizione}" />
													</span>											
												</td>
												<td class="text-center w50p">
													<c:choose>
														<c:when test="${not empty monitoraggioProtocollo.codiceProcesso}">
															<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/${GenericConstants.FLAG_TYPE_RICEVUTA_PROTOCOLLAZIONE}/${monitoraggioProtocollo.codiceProcesso}" data-toggle="tooltip" title="Scarica Ricevuta di Protocollazione"><span class="far fa-file-pdf"></span></a>
														</c:when>
														<c:otherwise>
															<span data-toggle="tooltip" title="Nessuna ricevuta di protocollazione" class="fas fa-ban fa-disabled"></span>
														</c:otherwise>
													</c:choose>
												</td>
												<td class="text-center w50p">
													<c:if test="${fn:contains([ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO, ConfigConstants.CONFIG_CODICE_STATO_IN_REVISIONE], monitoraggioProtocollo.pianoOrganizzativo.stato.config.codice)}">
														<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/${GenericConstants.FLAG_TYPE_MODULI_DA_PROTOCOLLARE}/${monitoraggioProtocollo.pianoOrganizzativo.key}" data-toggle="tooltip" title="Scarica Archivio Moduli da Protocollare"><span class="far fa-file-archive"></span></a>
													</c:if>
													
													<c:if test="${not fn:contains([ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO, ConfigConstants.CONFIG_CODICE_STATO_IN_REVISIONE], monitoraggioProtocollo.pianoOrganizzativo.stato.config.codice)}">
														<c:choose>
															<c:when test="${not empty monitoraggioProtocollo.codiceProcesso}">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/${GenericConstants.FLAG_TYPE_MODULI_PROTOCOLLATI}/${monitoraggioProtocollo.codiceProcesso}" data-toggle="tooltip" title="Scarica Archivio Moduli Protocollati"><span class="far fa-file-archive"></span></a>
															</c:when>
															<c:otherwise>
																<span data-toggle="tooltip" title="Nessun archivio disponibile" class="fas fa-ban fa-disabled"></span>
															</c:otherwise>
														</c:choose>
													</c:if>
												</td>
												<td class="text-center w50p">
													<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/${GenericConstants.FLAG_TYPE_MODULI_DI_QUALITA}/${monitoraggioProtocollo.pianoOrganizzativo.key}" data-toggle="tooltip" title="Scarica Archivio Moduli di Qualita"><span class="far fa-file-archive"></span></a>
												</td>
												<td class="text-center w50p">
													<c:choose>
														<c:when test="${monitoraggioProtocollo.ultimoMonitoraggioControllo.statoControllo.priorita le 1}">
															<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_CRONOLOGIA_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_EXPORT}/XLSX/${monitoraggioProtocollo.pianoOrganizzativo.key}/${monitoraggioProtocollo.ultimoMonitoraggioControllo.codiceProcesso}" data-toggle="tooltip" title="Scarica Errori (formato Excel)"><span class="far fa-file-excel"></span></a>
														</c:when>
														<c:otherwise>
															<span data-toggle="tooltip" title="Nessun errore rilevato" class="fas fa-ban fa-disabled"></span>
														</c:otherwise>
													</c:choose>
												</td>
												<td class="text-center w50p">
													<c:choose>
														<c:when test="${fn:contains(ConfigConstants.CONFIG_STATI_APPROVATI_MODIFICATI, monitoraggioProtocollo.pianoOrganizzativo.stato.config.codice)}">
															<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/${GenericConstants.FLAG_TYPE_DELIBERA}/${monitoraggioProtocollo.pianoOrganizzativo.codiceProcessoDelibera}" data-toggle="tooltip" title="Scarica Documento di Delibera"><span class="far fa-file-pdf"></span></a>
														</c:when>
														<c:otherwise>
															<span data-toggle="tooltip" title="Nessuna delibera disponibile" class="fas fa-ban fa-disabled"></span>
														</c:otherwise>
													</c:choose>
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
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_WELCOME}" class="btn btn-default btn-lg" role="button">Indietro</a>
			</div>
		</div>
	</div>
</form:form>