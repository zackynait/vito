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

<form:form name="exportPianiOrganizzativiForm" action="#" method="post" role="form" modelAttribute="attribute" />

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
								<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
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
									<th class="text-center" colspan="2">Azioni</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty pianiOrganizzativi}">
										<tr><td class="text-center" colspan="8">Nessun piano organizzativo trovato.</td></tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="pianoOrganizzativo" items="${pianiOrganizzativi}">
											<tr data-piano-organizzativo-key="${pianoOrganizzativo.key}">
												<td class="text-nowrap"><c:out value="${pianoOrganizzativo.tempo.descrizione}" /></td>
												<td class="text-nowrap"><c:out value="${pianoOrganizzativo.versione.descrizione}" /><c:if test="${pianoOrganizzativo.isSimplified eq 'Y'}">_S</c:if></td>
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="${pianoOrganizzativo.ente.descrizioneEstesa}">
														${fn:length(pianoOrganizzativo.ente.descrizioneEstesa) gt 55 ? fn:substring(pianoOrganizzativo.ente.descrizioneEstesa, 0, 55).concat('...') : pianoOrganizzativo.ente.descrizioneEstesa}
													</span>
												</td>
												<td class="text-nowrap text-center">
													<c:choose>
														<c:when test="${not empty pianoOrganizzativo.ultimoMonitoraggioControllo and pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_VALIDATO_ERRORI_LIEVI}">
															<span data-toggle="tooltip" title="<c:out value="${pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-yellow"></span>
														</c:when>
														<c:when test="${not empty pianoOrganizzativo.ultimoMonitoraggioControllo and pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_VALIDATO}">
															<span data-toggle="tooltip" title="<c:out value="${pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-green"></span>
														</c:when>
														<c:when test="${not empty pianoOrganizzativo.ultimoMonitoraggioControllo and pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_ERRORI_GRAVI}">
															<span data-toggle="tooltip" title="<c:out value="${pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-red"></span>
														</c:when>
														<c:when test="${not empty pianoOrganizzativo.ultimoMonitoraggioControllo and pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_ERRORI_LIEVI}">
															<span data-toggle="tooltip" title="<c:out value="${pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-orange"></span>
														</c:when>
														<c:when test="${not empty pianoOrganizzativo.ultimoMonitoraggioControllo and pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_CONTROLLO_VERSIONE_PRECEDENTE}">
															<span data-toggle="tooltip" title="<c:out value="${pianoOrganizzativo.ultimoMonitoraggioControllo.statoControllo.descrizione}" />" class="fas fa-circle fa-burlywood"></span>
														</c:when>
														<c:otherwise>
															<span data-toggle="tooltip" title="NON CONTROLLATO" class="fas fa-circle"></span>
														</c:otherwise>
													</c:choose>
												</td>
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="${pianoOrganizzativo.stato.descrizione}">
														<c:out value="${fn:length(pianoOrganizzativo.stato.descrizione) gt 15 ? fn:substring(pianoOrganizzativo.stato.descrizione, 0, 15).concat('...') : pianoOrganizzativo.stato.descrizione}" />
													</span>											
												</td>
												<td class="text-center w50p">
													<c:choose>
														<c:when test='${fn:contains(ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO, pianoOrganizzativo.stato.config.codice)}'>
															<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modifica" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
														</c:when>
														<c:otherwise>
															<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="visualizza" data-toggle="tooltip" title="Visualizza"><span class="fas fa-file"></span></a>
														</c:otherwise>
													</c:choose>
												</td>
												<td class="text-center w50p">
													<c:choose>
														<c:when test='${pianoOrganizzativo.flagDeleteEnabled eq "Y"}'>
															<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="elimina" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
														</c:when>
														<c:otherwise>
															<span class="fas fa-trash fa-disabled"></span>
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
				<span class="pull-right">
					<div class="btn-group dropup">
						<button type="button" class="btn btn-default btn-lg">Funzioni</button>
						<button type="button" class="btn btn-default btn-lg dropdown-toggle" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
							<span class="caret"></span>
							<span class="sr-only">Toggle Dropdown</span>
						</button>
						<ul class="dropdown-menu pull-right">
							<li><a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_STATI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="stato">Gestione stato</a></li>
							<li><a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_EXPORT}/XLSX" id="export">Esporta in Excel</a></li>
						</ul>
					</div>
					&nbsp;&nbsp;<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/1" id="nuovo" class="btn btn-default btn-lg" role="button">Nuovo</a>
				</span>
			</div>
		</div>
	</div>
</form:form>