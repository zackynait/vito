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
	<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_MODULI}/${ATTRIBUTE_CURRENT_TYPE}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
		<form:hidden path="key" />
		
		<div class="row">
			<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
				<div class="panel panel-default panel-with-table">
					<div class="panel-heading"><strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Elenco</strong></div>
					<div class="panel-body">
						<div class="table-responsive">
							<table class="table table-bordered table-striped">
								<thead class="header-color">
									<tr>
										<th>Documento</th>
										<th>Formato</th>
										<th>Data</th>
										<th class="text-center" colspan="4">Azioni</th>
									</tr>
								</thead>
								<tbody>
									<c:choose>
										<c:when test="${empty pianoOrganizzativoDocumenti}">
											<tr><td class="text-center" colspan="7">Nessun documento trovato.</td></tr>
										</c:when>
										<c:otherwise>
											<c:forEach var="pianoOrganizzativoDocumento" items="${pianoOrganizzativoDocumenti}">
												<tr data-piano-organizzativo-documento-key="${pianoOrganizzativoDocumento.key}">
													<td class="text-nowrap">
														<span data-toggle="tooltip" title="<c:out value="${pianoOrganizzativoDocumento.documento.descrizione}" />">
															${fn:length(pianoOrganizzativoDocumento.documento.descrizione) gt 80 ? fn:substring(pianoOrganizzativoDocumento.documento.descrizione, 0, 80).concat('...') : pianoOrganizzativoDocumento.documento.descrizione}
														</span>
													</td>
													<td class="text-nowrap w50p"><c:out value="${pianoOrganizzativoDocumento.documento.formato.descrizione}" /></td>
													<td class="text-nowrap w150p">
														<c:choose>
															<c:when test="${not empty pianoOrganizzativoDocumento.dataProcesso}">
																<fmt:formatDate value="${pianoOrganizzativoDocumento.dataProcesso}" pattern="dd/MM/yyyy HH:mm:ss" />
															</c:when>
															<c:otherwise>
																-
															</c:otherwise>
														</c:choose>
													</td>
													<td class="text-center w50p">
														<c:choose>
															<c:when test="${not empty pianoOrganizzativoDocumento.utenteProcesso}">
																<span data-toggle="tooltip" title="${pianoOrganizzativoDocumento.utenteProcesso}" class="fa-solid fa-user"></span>
															</c:when>
															<c:otherwise>
																-
															</c:otherwise>
														</c:choose>
													</td>
													<td class="text-center w50p">
														<c:if test="${pianoOrganizzativoDocumento.documento.tipologiaCaricamento.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_UPL}">
															<c:choose>
																<c:when test="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and fn:contains([ConfigConstants.CONFIG_CODICE_PERMESSO_ALL, ConfigConstants.CONFIG_CODICE_PERMESSO_WRITE], pianoOrganizzativoDocumento.permessoAttivo.config.codice)}">
																	<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_MODULI}/${ATTRIBUTE_CURRENT_TYPE}${SpringConstants.REQUEST_MAPPING_UPLOAD}" id="allega" data-toggle="tooltip" title="Allega documento"><span class="fas fa-file-upload"></span></a>
																</c:when>
																<c:otherwise>
																	<a href="javascript:void(0);" data-toggle="tooltip" title="Allega documento non disponibile"><span class="fas fa-file-upload fa-disabled"></span></a>
																</c:otherwise>
															</c:choose>
														</c:if>
														<c:if test="${pianoOrganizzativoDocumento.documento.tipologiaCaricamento.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_GEN}">
															<c:choose>
																<c:when test="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and fn:contains([ConfigConstants.CONFIG_CODICE_PERMESSO_ALL, ConfigConstants.CONFIG_CODICE_PERMESSO_WRITE], pianoOrganizzativoDocumento.permessoAttivo.config.codice)}">
																	<c:choose>
																		<c:when test="${pianoOrganizzativoDocumento.statoDocumento.priorita ne 1}">
																			<a href="${pageContext.request.contextPath}${pianoOrganizzativoDocumento.documento.documentoProcedura.procedura.link}" id="genera" data-toggle="tooltip" title="Genera documento"><span class="fas fa-cogs"></span></a>
																		</c:when>
																		<c:otherwise>
																			<a href="javascript:void(0);" data-toggle="tooltip" title="Genera documento non disponibile"><span class="fas fa-cogs fa-disabled"></span></a>
																		</c:otherwise>
																	</c:choose>
																</c:when>
																<c:otherwise>
																	<a href="javascript:void(0);" data-toggle="tooltip" title="Genera documento non disponibile"><span class="fas fa-cogs fa-disabled"></span></a>
																</c:otherwise>
															</c:choose>
														</c:if>
														<c:if test="${pianoOrganizzativoDocumento.documento.tipologiaCaricamento.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_PRE_CARICATO}">
															-
														</c:if>
													</td>
													<td class="text-center w50p">
														<c:choose>
															<c:when test="${pianoOrganizzativoDocumento.statoDocumento.priorita eq 1}">
																<span data-toggle="tooltip" title="<c:out value="${pianoOrganizzativoDocumento.statoDocumento.descrizione}" />" class="fa-solid fa-rotate fa-rotate-active"></span>
															</c:when>
															<c:when test="${pianoOrganizzativoDocumento.statoDocumento.priorita eq 2}">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_MODULI}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/${ATTRIBUTE_CURRENT_TYPE}/${pianoOrganizzativoDocumento.uuidProcesso}" id="download" data-toggle="tooltip" title="Download documento"><span class="fas fa-file-download"></span></a>
															</c:when>
															<c:when test="${pianoOrganizzativoDocumento.statoDocumento.priorita eq -1}">
																<span data-toggle="tooltip" title="${pianoOrganizzativoDocumento.statoDocumento.descrizione}" class="fas fa-exclamation-triangle fa-alert-danger"></span>
															</c:when>
															<c:otherwise>
																<span data-toggle="tooltip" title="Download documento non disponibile" class="fas fa-file-download fa-disabled" ></span>
															</c:otherwise>
														</c:choose>
													</td>
													<td class="text-center w50p">
														<c:if test="${fn:contains([ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_UPL, ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_GEN], pianoOrganizzativoDocumento.documento.tipologiaCaricamento.config.codice)}">
															<c:choose>
																<c:when test="${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and fn:contains([ConfigConstants.CONFIG_CODICE_PERMESSO_ALL, ConfigConstants.CONFIG_CODICE_PERMESSO_WRITE], pianoOrganizzativoDocumento.permessoAttivo.config.codice) and not fn:contains([0, 1], pianoOrganizzativoDocumento.statoDocumento.priorita) and not empty pianoOrganizzativoDocumento.uuidProcesso}">
																	<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_MODULI}/${ATTRIBUTE_CURRENT_TYPE}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="elimina" data-toggle="tooltip" title="Elimina documento"><span class="fas fa-trash"></span></a>
																</c:when>
																<c:otherwise>
																	<a href="javascript:void(0);" data-toggle="tooltip" title="Elimina documento non disponibile"><span class="fas fa-trash fa-disabled"></span></a>
																</c:otherwise>
															</c:choose>
														</c:if>
														<c:if test="${pianoOrganizzativoDocumento.documento.tipologiaCaricamento.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_CARICAMENTO_PRE_CARICATO}">
															-
														</c:if>
													</td>
												</tr>
											</c:forEach>									
										</c:otherwise>
									</c:choose>
								</tbody>
							</table>
						</div>
					</div>
				</div>
				
				<div id="well-buttons" class="well well-transparent well-sm">
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_WELCOME}" class="btn btn-default btn-lg" role="button">Indietro</a>
					<span class="pull-right">
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_MODULI}/${ATTRIBUTE_CURRENT_TYPE}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" class="btn btn-default btn-lg" role="button">Aggiorna</a>
					</span>
				</div>
			</div>
		</div>
	</form:form>
</c:if>