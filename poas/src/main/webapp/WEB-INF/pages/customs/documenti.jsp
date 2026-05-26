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

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
								<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
									<div class="form-group">
										<label for="descrizioneFilter">Descrizione:</label>
										<form:input path="descrizioneFilter" autocomplete="off" cssClass="form-control" />
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
									<div class="form-group">
										<label for="keyFormatoFilter">Formato:</label>
										<form:select path="keyFormatoFilter" cssClass="form-control">
											<form:option value="">Seleziona un formato...</form:option>
											<form:options items="${formati}" itemValue="key" itemLabel="descrizione" />
										</form:select>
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
				<div class="panel-heading"><strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Elenco</strong></div>
				<div class="panel-body">
					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<thead class="header-color">
								<tr>
									<th>Descrizione</th>
									<th>Documento<br/>da Inviare ?</th>
									<th>Documento<br/>Obbligatorio ?</th>
									<th>Tipologia<br/>Documento</th>
									<th>Modalit&agrave;<br/>Caricamento</th>
									<th>Formato</th>
									<th class="text-center" colspan="2">Azioni</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty documenti}">
										<tr><td class="text-center" colspan="8">Nessun documento trovato.</td></tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="documento" items="${documenti}">
											<tr data-documento-key="<c:out value="${documento.key}" />">
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="<c:out value="${documento.descrizione}" />">
														${fn:length(documento.descrizione) gt 45 ? fn:substring(documento.descrizione, 0, 45).concat('...') : documento.descrizione}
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
												<td class="text-center">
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
												<td><c:out value="${documento.tipologiaCaricamento.descrizione}" /></td>
												<td class="text-nowrap"><c:out value="${documento.formato.descrizione}" /></td>
												<td class="text-center w50p">
													<a id="modifica" href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
												</td>
												<td class="text-center w50p" data-numero-occorrenze="<c:out value="${documento.numeroOccorrenzePianiOrganizzativi}" />">
													<c:choose>
														<c:when test="${documento.numeroOccorrenzePianiOrganizzativi eq 0}">
															<a id="elimina" href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_MANAGE}" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
														</c:when>
														<c:otherwise>
															<a id="elimina" href="javascript:void(0);" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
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
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="nuovo" class="btn btn-default btn-lg" role="button">Nuovo</a>
				</span>
			</div>
		</div>
	</div>
</form:form>