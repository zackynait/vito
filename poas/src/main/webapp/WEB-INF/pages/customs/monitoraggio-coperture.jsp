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

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
								<div class="col-xs-12 col-sm-12 col-md-9 col-lg-9">
									<div class="form-group">
										<label for="keyEnteFilter">Ente:</label>
										<form:select path="keyEnteFilter" cssClass="form-control">
											<form:option value="">Seleziona una tipologia...</form:option>
											<form:options items="${enti}" itemValue="key" itemLabel="descrizioneEstesa" />
										</form:select>
									</div>
								</div>
							</div>
							<div class="row">
								<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
									<div class="form-group">
										<label for="keyRilevazioneFilter">Data Rilevazione:</label>
										<form:select path="keyRilevazioneFilter" cssClass="form-control">
											<form:option value="">Seleziona una data...</form:option>
											<form:options items="${rilevazioni}" itemValue="key" itemLabel="dataRilevazione" />
										</form:select>
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-4 col-lg-4">
									<div class="form-group">
										<label for="keyStatoRilevazioneFilter">Stato:</label>
										<form:select path="keyStatoRilevazioneFilter" cssClass="form-control">
											<form:option value="">Seleziona uno stato...</form:option>
											<form:options items="${statoRilevazioni}" itemValue="key" itemLabel="descrizione" />
										</form:select>
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-2 col-md-offset-3 col-lg-2 col-lg-offset-3">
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
									<th>Ente</th>
									<th>Data Rilevazione</th>
									<th>Data Scadenza</th>
									<th>Stato</th>
									<th class="text-center">Azioni</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty rilevazioniPianiOrganizzativi}">
										<tr><td class="text-center" colspan="6">Nessuna rilevazione trovata.</td></tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="rilevazionePianoOrganizzativo" items="${rilevazioniPianiOrganizzativi}">
											<tr data-rilevazione-key="${rilevazionePianoOrganizzativo.key}">
												<td class="text-nowrap"><c:out value="${rilevazionePianoOrganizzativo.pianoOrganizzativo.tempo.descrizione}" /></td>
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="${rilevazionePianoOrganizzativo.pianoOrganizzativo.ente.descrizioneEstesa}">
														${fn:length(rilevazionePianoOrganizzativo.pianoOrganizzativo.ente.descrizioneEstesa) gt 55 ? fn:substring(rilevazionePianoOrganizzativo.pianoOrganizzativo.ente.descrizioneEstesa, 0, 55).concat('...') : rilevazionePianoOrganizzativo.pianoOrganizzativo.ente.descrizioneEstesa}
													</span>
												</td>
												<td class="text-nowrap"><c:out value="${rilevazionePianoOrganizzativo.rilevazione.dataRilevazione}" /></td>
												<td class="text-nowrap"><c:out value="${rilevazionePianoOrganizzativo.dataScadenza}" /></td>
												<td class="text-nowrap"><c:out value="${rilevazionePianoOrganizzativo.statoRilevazione.descrizione}" /></td>
												<td class="text-center w50p">
													<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modify" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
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