<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="jsCustom"><tiles:getAsString name="js-custom" ignore="true" /></c:set>
<script type="text/javascript" src='<spring:url value="${jsCustom}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>

<tiles:insertAttribute name="body" />

<c:if test="${not empty ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO}">
	<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
											<label for="codiceFilter">Codice:</label>
											<form:input path="codiceFilter" autocomplete="off" cssClass="form-control" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-9 col-lg-9">
										<div class="form-group">
											<label for="descrizioneFilter">Denominazione:</label>
											<form:input path="descrizioneFilter" autocomplete="off" cssClass="form-control" />
										</div>
									</div>
								</div>
								<div class="row">
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<div class="form-group">
											<label for="keyDirezioneFilter">Direzione Funzionale:</label>
											<form:select path="keyDirezioneFilter" cssClass="form-control">
												<form:option value="">Seleziona una direzione...</form:option>
												<form:options items="${direzioni}" itemValue="key" itemLabel="descrizione" />
											</form:select>
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<div class="form-group">
											<label for="keyAzioneFilter">Azione:</label>
											<form:select path="keyAzioneFilter" cssClass="form-control">
												<form:option value="">Seleziona un&apos;azione...</form:option>
												<form:options items="${azioni}" itemValue="key" itemLabel="descrizione" />
											</form:select>
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2">
										<div class="form-group">
											<label for="dataModificaDaFilter">Data Modifica (Da):</label>
											<div class="input-group date">
												<form:input path="dataModificaDaFilter" autocomplete="off" cssClass="form-control" />
												<div class="input-group-addon">
													<span class="fas fa-calendar-alt"></span>
												</div>
											</div>
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2">
										<div class="form-group">
											<label for="dataModificaAFilter">Data Modifica (A):</label>
											<div class="input-group date">
												<form:input path="dataModificaAFilter" autocomplete="off" cssClass="form-control" />
												<div class="input-group-addon">
													<span class="fas fa-calendar-alt"></span>
												</div>
											</div>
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
										<th>Codice</th>
										<th>Denominazione</th>
										<th>Direzione Funzionale</th>
										<th>Capofila</th>
										<th>Azione</th>
										<th>Data Attivazione</th>
										<th>Data Modifica</th>
										<c:choose>
											<c:when test="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y'}">
												<th class="text-center" colspan="2">Azioni</th>
											</c:when>
											<c:when test="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}">
												<th class="text-center" colspan="5">Azioni</th>
											</c:when>
								<c:when test="${fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y'}">
												<th class="text-center" colspan="4">Azioni</th>
											</c:when>
											<c:otherwise>
												<th class="text-center" colspan="2">Azioni</th>
											</c:otherwise>
										</c:choose>
									</tr>
								</thead>
								<tbody>
									<c:choose>
										<c:when test="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y' and not fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
											<tr><td class="text-center" colspan="9">Nel POAS semplificato non sei abilitato a modificare.</td></tr>
										</c:when>
										<c:when test="${empty dipartimentiFunzionali}">
											<tr><td class="text-center" colspan="<c:out value="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() ? 12 : 9}" />">Nessun dipartimento trovato.</td></tr>
										</c:when>
										<c:otherwise>
											<c:forEach var="dipartimentoFunzionale" items="${dipartimentiFunzionali}">
												<tr data-dipartimento-funzionale-key="${dipartimentoFunzionale.key}" data-numero-unita-organizzative="${dipartimentoFunzionale.dipartimentoFunzionaleUnitaOrganizzative.size()}">
													<td class="text-nowrap"><c:out value="${dipartimentoFunzionale.codice}" /></td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="${dipartimentoFunzionale.descrizione}">
															${fn:length(dipartimentoFunzionale.descrizione) gt 20 ? fn:substring(dipartimentoFunzionale.descrizione, 0, 20).concat('...') : dipartimentoFunzionale.descrizione}
														</span>
													</td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="${dipartimentoFunzionale.direzione.descrizione}">
															${fn:length(dipartimentoFunzionale.direzione.descrizione) gt 20 ? fn:substring(dipartimentoFunzionale.direzione.descrizione, 0, 20).concat('...') : dipartimentoFunzionale.direzione.descrizione}
														</span>
													</td>
													<td class="text-nowrap">
														<c:out value="${dipartimentoFunzionale.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and dipartimentoFunzionale.dipartimentoFunzionaleEnti[0].flagCapofila eq 'Y' ? 'Si' : 'No'}" /><br/>
													</td>
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="${dipartimentoFunzionale.azione.descrizione}">
															${fn:length(dipartimentoFunzionale.azione.descrizione) gt 12 ? fn:substring(dipartimentoFunzionale.azione.descrizione, 0, 12).concat('...') : dipartimentoFunzionale.azione.descrizione}
														</span>
													</td>
													<td class="text-nowrap">
														<c:choose>
															<c:when test='${dipartimentoFunzionale.flagApprovazioneDataAttuazione eq "Y"}'>
																<span>DATA APPROVAZIONE</span> 
															</c:when>
															<c:otherwise>
																<c:out value="${dipartimentoFunzionale.dataAttuazione}" />
															</c:otherwise>
														</c:choose>
													</td>
													<td class="text-nowrap">
														<c:choose>
															<c:when test='${not empty dipartimentoFunzionale.dataModifica}'>
																<fmt:formatDate value="${dipartimentoFunzionale.dataModifica}" pattern="dd/MM/yyyy HH:mm" />
															</c:when>
															<c:otherwise>
																<fmt:formatDate value="${dipartimentoFunzionale.dataInserimento}" pattern="dd/MM/yyyy HH:mm" />
															</c:otherwise>
														</c:choose>
													</td>
													<td class="text-center w50p">
														<c:choose>
															<c:when test="${not empty dipartimentoFunzionale.utenteModifica}">
																<span data-toggle="tooltip" title="${dipartimentoFunzionale.utenteModifica}" class="fa-solid fa-user"></span>
															</c:when>
															<c:otherwise>
																<span data-toggle="tooltip" title="${dipartimentoFunzionale.utenteInserimento}" class="fa-solid fa-user"></span>
															</c:otherwise>
														</c:choose>
													</td>
													<c:choose>
														<c:when test="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y'}">
															<td class="text-center w45p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="visualizza" data-toggle="tooltip" title="Visualizza"><span class="fas fa-file"></span></a>
															</td>
														</c:when>
														<c:when test='${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}'>
															<td class="text-center w45p">
																<c:choose>
																	<c:when test="${empty dipartimentoFunzionale.flagRiepilogoAccettazione or dipartimentoFunzionale.flagRiepilogoAccettazione eq 'ND'}">
																		<span class="fa-solid fa-triangle-exclamation fa-orange" data-toggle="tooltip" title="Da Confermare"></span>
																	</c:when>
																	<c:when test="${dipartimentoFunzionale.flagRiepilogoAccettazione eq 'Y'}">
																		<span class="fa-solid fa-circle-xmark fa-green" data-toggle="tooltip" title="Confermato"></span>
																	</c:when>
																	<c:when test="${dipartimentoFunzionale.flagRiepilogoAccettazione eq 'N'}">
																		<span class="fa-solid fa-circle-xmark fa-red" data-toggle="tooltip" title="Rifiutato"></span>
																	</c:when>
																	<c:otherwise>-</c:otherwise>
																</c:choose>
															</td>
															<td class="text-center w45p">
																<c:choose>
																	<c:when test="${dipartimentoFunzionale.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and dipartimentoFunzionale.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE and dipartimentoFunzionale.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE and dipartimentoFunzionale.flagRiepilogoPianoOrganizzativoProposto eq 'Y'}">
																		<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="undo" data-toggle="tooltip" title="Ripristina all'ultima versione approvata"><span class="fa-solid fa-arrow-rotate-left"></span></a>
																	</c:when>
																	<c:otherwise>
																		<span data-toggle="tooltip" title="Non disponibile" class="fa-solid fa-arrow-rotate-left fa-disabled"></span>
																	</c:otherwise>
																</c:choose>
															</td>
															<td class="text-center w45p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modifica" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
															</td>
															<td class="text-center w45p">
																<c:choose>
																	<c:when test="${dipartimentoFunzionale.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE and dipartimentoFunzionale.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and dipartimentoFunzionale.flagRiepilogoPianoOrganizzativoProposto eq 'Y'}">
																		<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="elimina" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
																	</c:when>
																	<c:otherwise>
																		<span data-toggle="tooltip" title="Non disponibile" class="fas fa-trash fa-disabled"></span>
																	</c:otherwise>
																</c:choose>
															</td>
														</c:when>
														<c:when test="${fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y'}">
															<td class="text-center w45p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="copia" data-toggle="tooltip" title="Copia"><span class="far fa-copy"></span></a>
															</td>
															<td class="text-center w45p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modifica" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
															</td>
															<td class="text-center w45p">
																<c:choose>
																	<c:when test="${dipartimentoFunzionaleInteraziendale.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE}">
																		<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="elimina" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
																	</c:when>
																	<c:otherwise>
																		<span data-toggle="tooltip" title="Non disponibile" class="fas fa-trash fa-disabled"></span>
																	</c:otherwise>
																</c:choose>
															</td>
														</c:when>
														<c:otherwise>
															<td class="text-center w45p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="visualizza" data-toggle="tooltip" title="Visualizza"><span class="fas fa-file"></span></a>
															</td>
														</c:otherwise>
													</c:choose>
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
					<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified ne 'Y'}">
						<span class="pull-right">
							<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="nuovo" class="btn btn-default btn-lg" role="button">Nuovo</a>
						</span>
					</c:if>
				<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y'}">
					<span class="pull-right">
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="nuovo" class="btn btn-default btn-lg" role="button">Nuovo</a>
					</span>
				</c:if>
				</div>
			</div>
		</div>
	</form:form>
</c:if>

<script>
console.log('=== DEBUG ===');
console.log('isSimplified:', '${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified}');
console.log('Stato:', '${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice}');
console.log('Ruolo:', '${ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC}');
console.log('Ruolo Piano:', '${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}');
console.log('Ruolo Admin:', '${fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}');
console.log('=== END DEBUG ===');
</script>
