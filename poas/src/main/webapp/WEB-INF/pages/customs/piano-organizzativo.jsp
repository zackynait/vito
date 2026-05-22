<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<span class="h2"><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /></span>
	</div>
</div>

<hr/>

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="keyTempoFilter" />
	<form:hidden path="keyVersioneFilter" />
	<form:hidden path="keyTipologiaEnteFilter" />
	<form:hidden path="keyEnteFilter" />
	<form:hidden path="keyStatoFilter" />
	<form:hidden path="keyStatoControlloFilter" />
	<form:hidden path="key" />
	<input type="hidden" name="operation" value="${empty operation ? 'INSERT' : operation}" />
	
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default panel-with-table2">
				<div class="panel-heading">
					<c:if test="${operation eq 'MODIFY'}">
						<strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Modifica</strong>
					</c:if>
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Periodo (Da-A):&nbsp;</label>
								<c:out value="${attribute.tempo.descrizione}" />
								<form:hidden path="tempo.key" />
								<form:hidden path="tempo.periodoDa" />
								<form:hidden path="tempo.periodoA" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Versione:&nbsp;</label>
								<c:out value="${attribute.versione.descrizione}" /><c:if test="${attribute.isSimplified eq 'Y'}">_S</c:if>
								<form:hidden path="versione.key" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Ente:&nbsp;</label>
								<c:out value="${attribute.ente.descrizioneEstesa}" />
								<form:hidden path="ente.key" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Stato:&nbsp;</label>
								<c:out value="${attribute.stato.descrizione}" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Data Inizio Validit&agrave;:&nbsp;</label>
								<fmt:formatDate value="${attribute.dataInizioValidita}" pattern="dd/MM/yyyy" />
								<form:hidden path="dataInizioValidita" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="dataFineValidita">
									<c:choose>
										<c:when test="${attribute.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO}">
											Data Fine Validit&agrave;:&nbsp;<strong class="text-danger">(*)</strong>
										</c:when>
										<c:otherwise>
											Data Fine Validit&agrave;:&nbsp;
										</c:otherwise>
									</c:choose>
								</label>
								<div class="input-group date">
									<c:choose>
										<c:when test="${attribute.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO}">
											<form:input path="dataFineValidita" class="form-control" cssErrorClass="form-control input-error" />
											<div class="input-group-addon">
												<span class="fas fa-calendar-alt"></span>
											</div>
										</c:when>
										<c:otherwise>
											<fmt:formatDate value="${attribute.dataFineValidita}" pattern="dd/MM/yyyy" />
											<form:hidden path="dataFineValidita" />
										</c:otherwise>
									</c:choose>
								</div>
								<form:errors path="dataFineValidita" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="dataInizioProtocollazione">
									<c:choose>
										<c:when test="${attribute.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO}">
											Data Inizio Protocollazione:&nbsp;<strong class="text-danger">(*)</strong>
										</c:when>
										<c:otherwise>
											Data Inizio Protocollazione:&nbsp;
										</c:otherwise>
									</c:choose>
								</label>
								<div class="input-group date">
									<c:choose>
										<c:when test="${attribute.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO}">
											<form:input path="dataInizioProtocollazione" class="form-control" cssErrorClass="form-control input-error" />
											<div class="input-group-addon">
												<span class="fas fa-calendar-alt"></span>
											</div>
										</c:when>
										<c:otherwise>
											<fmt:formatDate value="${attribute.dataInizioProtocollazione}" pattern="dd/MM/yyyy" />
											<form:hidden path="dataInizioProtocollazione" />
										</c:otherwise>
									</c:choose>
								</div>
								<form:errors path="dataInizioProtocollazione" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="dataFineProtocollazione">
									<c:choose>
										<c:when test="${attribute.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO}">
											Data Fine Protocollazione:&nbsp;<strong class="text-danger">(*)</strong>
										</c:when>
										<c:otherwise>
											Data Fine Protocollazione:&nbsp;
										</c:otherwise>
									</c:choose>
								</label>
								<div class="input-group date">
									<c:choose>
										<c:when test="${attribute.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO}">
											<form:input path="dataFineProtocollazione" class="form-control" cssErrorClass="form-control input-error" />
											<div class="input-group-addon">
												<span class="fas fa-calendar-alt"></span>
											</div>
										</c:when>
										<c:otherwise>
											<fmt:formatDate value="${attribute.dataFineProtocollazione}" pattern="dd/MM/yyyy" />
											<form:hidden path="dataFineProtocollazione" />
										</c:otherwise>
									</c:choose>
								</div>
								<form:errors path="dataFineProtocollazione" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Ricevuta Protocollazione:&nbsp;</label>
								<c:choose>
									<c:when test="${not empty attribute.ultimaProtocollazione.codiceProcesso}">
										<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/ricevuta-protocollazione/${attribute.ultimaProtocollazione.codiceProcesso}" data-toggle="tooltip" title="Scarica Ricevuta Protocollazione"><span class="far fa-file-pdf"></span></a>
									</c:when>
									<c:otherwise>
										-
									</c:otherwise>
								</c:choose>
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Data Approvazione:&nbsp;</label>
								<c:choose>
									<c:when test="${not empty attribute.dataApprovazione}">
										<fmt:formatDate value="${attribute.dataApprovazione}" pattern="dd/MM/yyyy" />
									</c:when>
									<c:otherwise>
										-
									</c:otherwise>
								</c:choose>
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Numero Delibera:&nbsp;</label>
								<c:choose>
									<c:when test="${not empty attribute.numeroDelibera}">
										<c:out value="${attribute.numeroDelibera}" />
									</c:when>
									<c:otherwise>
										-
									</c:otherwise>
								</c:choose>
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc" for="codiceProcessoDelibera">Documento Delibera:&nbsp;</label>
								<c:choose>
									<c:when test="${not empty attribute.codiceProcessoDelibera}">
										<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOWNLOAD}/delibera/${attribute.codiceProcessoDelibera}" data-toggle="tooltip" title="Scarica Documento di Delibera"><span class="far fa-file-pdf"></span></a>
									</c:when>
									<c:otherwise>
										-
									</c:otherwise>
								</c:choose>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="table-responsive">
								<table class="table table-bordered table-striped">
									<thead class="header-color">
										<tr>
											<th class="text-center w50p">
												<input type="checkbox" name="flagDocumenti" value="Y" ${attribute.pianoOrganizzativoDocumenti.size() eq documenti.size() ? "checked" : ""} />
											</th>
											<th>Documento</th>
											<th>Documento<br/>da Inviare ?</th>
											<th>Documento<br/>Obbligatorio ?</th>
											<th>Tipologia<br/>Documento</th>
											<th>Formato</th>
										</tr>
									</thead>
									<tbody>
										<c:choose>
											<c:when test="${empty documenti}">
												<tr><td class="text-center" colspan="6">Nessun documento trovato.</td></tr>
											</c:when>
											<c:otherwise>
												<c:forEach var="documento" varStatus="status" items="${documenti}">
													<tr>
														<td class="text-nowrap text-center">
															<c:set var="flagDocumentoFound" value="N" />
															<c:set var="pianoOrganizzativoDocumentoKey" value="" />
																		
															<c:forEach var="pianoOrganizzativoDocumento" items="${attribute.pianoOrganizzativoDocumenti}">
																<c:if test="${pianoOrganizzativoDocumento.documento.key eq documento.key}">
																	<c:set var="flagDocumentoFound" value="Y" />
																	<c:set var="pianoOrganizzativoDocumentoKey" value="${pianoOrganizzativoDocumento.key}" />
																</c:if>
															</c:forEach>
															
															<input type="checkbox" name="pianoOrganizzativoDocumenti[${status.index}].documento.key" value="${documento.key}" ${flagDocumentoFound eq "Y" ? "checked" : ""} />
															<input type="hidden" name="pianoOrganizzativoDocumenti[${status.index}].key" value="${pianoOrganizzativoDocumentoKey}" ${flagDocumentoFound eq "Y" ? "" : "disabled"} />
														</td>
														<td class="text-nowrap">
															<span data-toggle="tooltip" title="${documento.descrizione}">
																${fn:length(documento.descrizione) gt 70 ? fn:substring(documento.descrizione, 0, 70).concat('...') : documento.descrizione}
															</span>
														</td>
														<td class="text-nowrap">
															<c:choose>
																<c:when test='${documento.flagInvio eq "Y"}'>Si</c:when>
																<c:otherwise>No</c:otherwise>
															</c:choose>
														</td>
														<td class="text-nowrap">
															<c:choose>
																<c:when test='${documento.flagObbligatorio eq "Y"}'>Si</c:when>
																<c:otherwise>No</c:otherwise>
															</c:choose>
														</td>
														<td class="text-nowrap text-center">
															<c:choose>
																<c:when test='${documento.tipologiaDocumento.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_PROTOCOLLAZIONE}'>
																	<span class="fa-solid fa-file fa-red" data-toggle="tooltip" title="${documento.tipologiaDocumento.descrizione}"></span>
																</c:when>
																<c:when test='${documento.tipologiaDocumento.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_QUALITA}'>
																	<span class="fa-solid fa-file fa-green" data-toggle="tooltip" title="${documento.tipologiaDocumento.descrizione}"></span>
																</c:when>
																<c:when test='${documento.tipologiaDocumento.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_DOCUMENTO_MOD_ACCR}'>
																	<span class="fa-solid fa-file fa-burlywood" data-toggle="tooltip" title="${documento.tipologiaDocumento.descrizione}"></span>
																</c:when>
																<c:otherwise>-</c:otherwise>
															</c:choose>
														</td>
														<td class="text-nowrap"><c:out value="${documento.formato.descrizione}" /></td>
													</tr>
												</c:forEach>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<c:if test="${attribute.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO}">
					<span class="pull-right">
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
					</span>
				</c:if>
			</div>
		</div>
	</div>
</form:form>