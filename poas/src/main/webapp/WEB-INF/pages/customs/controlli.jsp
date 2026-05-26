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
	<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_CONTROLLI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
		<form:hidden path="uuid" />
		
		<div class="row">
			<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
				<div class="panel panel-default panel-with-table">
					<div class="panel-heading"><strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Elenco</strong></div>
					<div class="panel-body">
						<div class="table-responsive">
							<table class="table table-bordered table-striped">
								<thead class="header-color">
									<tr>
										<th>Esito</th>
										<th>Data</th>
										<c:choose>
											<c:when test="${fn:contains(ConfigConstants.CONFIG_RUOLI_CONTROLLI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}">
												<th class="text-center" colspan="5">Azioni</th>
											</c:when>
											<c:otherwise>
												<th class="text-center" colspan="4">Azioni</th>
											</c:otherwise>
										</c:choose>
									</tr>
								</thead>
								<tbody>
									<c:choose>
										<c:when test="${empty controlli}">
											<tr><td class="text-center" colspan="${fn:contains(ConfigConstants.CONFIG_RUOLI_CONTROLLI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() ? 7 : 6}">Nessun controllo eseguito.</td></tr>
										</c:when>
										<c:otherwise>
											<c:forEach var="controllo" items="${controlli}">
												<tr>
													<td class="text-nowrap"><c:out value="${controllo.statoControllo.descrizione}" /></td>
													<td class="text-nowrap w150p"><fmt:formatDate value="${controllo.dataEsecuzione}" pattern="dd/MM/yyyy HH:mm:ss" /></td>
													<td class="text-nowrap text-center w50p">
														<span data-toggle="tooltip" title="${controllo.utenteEsecutore}" class="fa-solid fa-user"></span>
													</td>
													<td class="text-nowrap text-center w50p">
														<c:choose>
															<c:when test="${fn:contains([-1, -2, 1, 3], controllo.statoControllo.priorita) and controllo.numeroErroriPresenti ne 0}">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_CONTROLLI}${SpringConstants.REQUEST_MAPPING_EXPORT}/XLSX/${controllo.codiceProcesso}" data-toggle="tooltip" title="Export Errori (formato Excel)"><span class="far fa-file-excel"></span></a>
															</c:when>
															<c:otherwise>
																<span class="far fa-file-excel fa-disabled" data-toggle="tooltip" title="Export Errori (formato Excel)"></span>
															</c:otherwise>
														</c:choose>
													</td>
													<td class="text-nowrap text-center w50p">
														<c:choose>
															<c:when test="${fn:contains([-1, -2, 1, 3], controllo.statoControllo.priorita) and controllo.numeroErroriPresenti ne 0}">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_CONTROLLI}${SpringConstants.REQUEST_MAPPING_EXPORT}/PDF/${controllo.codiceProcesso}" data-toggle="tooltip" title="Export Errori (formato PDF)"><span class="far fa-file-pdf"></span></a>
															</c:when>
															<c:otherwise>
																<span class="far fa-file-excel fa-disabled" data-toggle="tooltip" title="Export Errori (formato PDF)"></span>
															</c:otherwise>
														</c:choose>
													</td>
													<td class="text-nowrap text-center w50p">
														<c:choose>
															<c:when test="${fn:contains([-1, 1, 3], controllo.statoControllo.priorita) and controllo.numeroGiustificazioniPresenti ne 0}">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_GIUSTIFICAZIONI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}/${controllo.codiceProcesso}" id="giustifica" data-toggle="tooltip" title="Dettaglio Errori Lievi"><span class="fas fa-tasks"></span></a>
															</c:when>
															<c:otherwise>
																<span class="fas fa-tasks fa-disabled" data-toggle="tooltip" title="Dettaglio Errori Lievi"></span>
															</c:otherwise>
														</c:choose>
													</td>
													<c:if test='${fn:contains(ConfigConstants.CONFIG_RUOLI_CONTROLLI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}'>
														<td class="text-nowrap text-center w50p">
															<c:choose>
																<c:when test="${fn:contains([1, 2], controllo.statoControllo.priorita) and controllo.flagProtocollazioneAttiva and controllo.ultimoCodiceProcesso eq controllo.codiceProcesso and not ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified}">
																	<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_CONTROLLI}${SpringConstants.REQUEST_MAPPING_PROTOCOL}" id="protocolla" data-toggle="tooltip" title="Protocolla"><span class="fas fa-cogs"></span></a>
																</c:when>
																<c:when test="${not fn:contains([1, 2], controllo.statoControllo.priorita) and controllo.flagProtocollazioneAttiva and controllo.ultimoCodiceProcesso eq controllo.codiceProcesso and not ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified}">
																	<span class="fas fa-cogs fa-disabled" data-toggle="tooltip" title="Protocolla"></span>
																</c:when>
																<c:otherwise>
																	-
																</c:otherwise>
															</c:choose>
														</td>
													</c:if>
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
					<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_MONITORAGGIO_CONTROLLI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}">
						<span class="pull-right">
							<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_CONTROLLI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="controlla" class="btn btn-primary btn-lg" role="button">Controlla</a>
						</span>
					</c:if>
				</div>
			</div>
		</div>
	</form:form>
</c:if>