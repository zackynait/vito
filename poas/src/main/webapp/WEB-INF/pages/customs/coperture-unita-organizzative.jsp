<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:set var="jsRiepilogo"><tiles:getAsString name="js-riepilogo" ignore="true" /></c:set>
<script type="text/javascript" src='<spring:url value="${jsRiepilogo}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>

<tiles:insertAttribute name="body-riepilogo" />

<c:if test="${not empty ATTRIBUTE_CURRENT_RILEVAZIONE}">
	<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_STRUTTURE}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
											<label for="codiceDipartimentoGestionaleFilter">Dipart./Direz.:</label>
											<form:input path="codiceDipartimentoGestionaleFilter" autocomplete="off" cssClass="form-control" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<div class="form-group">
											<label for="codiceFilter">Codice:</label>
											<form:input path="codiceFilter" autocomplete="off" cssClass="form-control" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
										<div class="form-group">
											<label for="descrizioneFilter">Denominazione:</label>
											<form:input path="descrizioneFilter" autocomplete="off" cssClass="form-control" />
										</div>
									</div>
								</div>
								<div class="row">
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<div class="form-group">
											<label for="keyTipologiaStrutturaFilter">Tipologia Struttura:</label>
											<form:select path="keyTipologiaStrutturaFilter" disabled='${attribute.flagTipologiaCoperturaFilter eq "Y"}' cssClass="form-control">
												<form:option value="">Seleziona una tipologia...</form:option>
												<form:options items="${tipologieStrutture}" itemValue="key" itemLabel="descrizioneEstesa" />
											</form:select>
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<div class="form-group">
											<label for="keyTipologiaCoperturaFilter">Tipologia Copertura:</label>
											<form:select path="keyTipologiaCoperturaFilter" disabled='${attribute.flagTipologiaCoperturaFilter eq "Y"}' cssClass="form-control">
												<form:option value="">Seleziona una tipologia...</form:option>
												<form:options items="${tipologieCoperture}" itemValue="key" itemLabel="descrizione" />
											</form:select>
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<label for="flagTipologiaCoperturaFilter" class="col-xs-12 col-sm-12 col-md-12 col-lg-12">&nbsp;</label>
										<label class="checkbox-inline">
											<form:checkbox path="flagTipologiaCoperturaFilter" value="Y" />
											coperture da inserire
										</label>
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
					<div class="panel-heading"><strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Elenco</strong></div>
					<div class="panel-body">
						<div class="table-responsive">
							<table class="table table-bordered table-striped table-valign-middle">
								<thead class="header-color">
									<tr>
										<th>Dipart./Direz.</th>
										<th>Codice</th>
										<th>Denominazione</th>
										<th>Presidio</th>
										<th>Tipol.</th>
										<th>Nominativo</th>
										<th>Codice Fiscale</th>
										<th>Tipol. Copertura</th>
										<th>Azioni</th>
									</tr>
								</thead>
								<tbody>
									<c:choose>
										<c:when test="${empty copertureUnitaOrganizzative}">
											<tr><td class="text-center" colspan="9">Nessuna struttura trovata.</td></tr>
										</c:when>
										<c:otherwise>
											<c:forEach var="coperturaUnitaOrganizzativa" varStatus="status" items="${copertureUnitaOrganizzative}">
												<tr data-copertura-unita-organizzativa-key="${coperturaUnitaOrganizzativa.key}">
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="<c:out value="${coperturaUnitaOrganizzativa.descrizioneDipartimentoGestionale}" />">
															<c:out value="${coperturaUnitaOrganizzativa.codiceDipartimentoGestionale}" />
														</span>
														<input type="hidden" name="copertureUnitaOrganizzative[${status.index}].key" value="${coperturaUnitaOrganizzativa.key}" />
														<input type="hidden" name="copertureUnitaOrganizzative[${status.index}].rilevazionePianoOrganizzativo.key" value="${coperturaUnitaOrganizzativa.rilevazionePianoOrganizzativo.key}" />
													</td>
													<td class="text-nowrap"><c:out value="${coperturaUnitaOrganizzativa.codice}" /></td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="<c:out value="${coperturaUnitaOrganizzativa.descrizione}" />">
															${fn:length(coperturaUnitaOrganizzativa.descrizione) gt 20 ? fn:substring(coperturaUnitaOrganizzativa.descrizione, 0, 20).concat('...') : coperturaUnitaOrganizzativa.descrizione}
														</span>
													</td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="<c:out value="${coperturaUnitaOrganizzativa.descrizionePresidioSource}" />">
															<c:out value="${coperturaUnitaOrganizzativa.codicePresidioSource}" />
														</span>
													</td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="<c:out value="${coperturaUnitaOrganizzativa.tipologiaStruttura.descrizione}" />">
															<c:out value="${coperturaUnitaOrganizzativa.tipologiaStruttura.codice}" />
														</span>
													</td>
													<td class="text-nowrap"><c:out value='${not empty coperturaUnitaOrganizzativa.nominativoTitolare ? coperturaUnitaOrganizzativa.nominativoTitolare : "-"}' /></td>
													<td class="text-nowrap"><c:out value='${not empty coperturaUnitaOrganizzativa.codiceFiscaleTitolare ? coperturaUnitaOrganizzativa.codiceFiscaleTitolare : "-"}' /></td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title='${not empty coperturaUnitaOrganizzativa.tipologiaCopertura ? coperturaUnitaOrganizzativa.tipologiaCopertura.descrizione : ""}'>
															${not empty coperturaUnitaOrganizzativa.tipologiaCopertura ? (fn:length(coperturaUnitaOrganizzativa.tipologiaCopertura.descrizione) gt 20 ? fn:substring(coperturaUnitaOrganizzativa.tipologiaCopertura.descrizione, 0, 20).concat('...') : coperturaUnitaOrganizzativa.tipologiaCopertura.descrizione) : "-"}
														</span>
													</td>
													<td class="text-center w45p">
														<c:choose>
															<c:when test='${fn:contains(ConfigConstants.CONFIG_RUOLI_MONITORAGGIO_COPERTURA, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_RILEVAZIONE.flagCoperturaStatoAttivo eq "Y" and ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_STRUTTURE}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modifica" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
															</c:when>
															<c:otherwise>
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_STRUTTURE}${SpringConstants.REQUEST_MAPPING_LOAD}" id="visualizza" data-toggle="tooltip" title="Visualizza"><span class="fas fa-file"></span></a>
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
					<c:if test='${fn:contains(ConfigConstants.CONFIG_RUOLI_MONITORAGGIO_COPERTURA, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_RILEVAZIONE.flagCoperturaStatoAttivo eq "Y" and ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
						<span class="pull-right">
							<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_STRUTTURE}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="confirm" class="btn btn-primary btn-lg" role="button" template="a-custom">Conferma</a>
						</span>
					</c:if>
				</div>
			</div>
		</div>
	</form:form>
</c:if>