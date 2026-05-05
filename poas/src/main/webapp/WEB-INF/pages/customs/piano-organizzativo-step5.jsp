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

<tiles:insertAttribute name="steps" />

<form:form id="previousForm" action="#" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="scelta" />
	<form:hidden path="periodoDa" />
	<form:hidden path="periodoA" />
	<form:hidden path="keyTempo" />
	<form:hidden path="dataInizioValidita" />
	<form:hidden path="dataFineValidita" />
	<form:hidden path="dataInizioProtocollazione" />
	<form:hidden path="dataFineProtocollazione" />
	<form:hidden path="flagPoasSemplificato" />
</form:form>

<form:form id="nextForm" action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/${step+1}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="scelta" />
	<form:hidden path="periodoDa" />
	<form:hidden path="periodoA" />
	<form:hidden path="keyTempo" />
	<form:hidden path="dataInizioValidita" />
	<form:hidden path="dataFineValidita" />
	<form:hidden path="dataInizioProtocollazione" />
	<form:hidden path="dataFineProtocollazione" />
	<form:hidden path="flagPoasSemplificato" />
	
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default panel-with-table">
				<div class="panel-heading">
					<strong>Nuovo Piano di Organizzazione - Step <c:out value="${step}" /> - Seleziona Documenti ed Enti</strong>
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio</strong></span>
				</div>
				<div class="panel-body">
					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<thead class="header-color">
								<tr>
									<th class="text-center w50p">
										<input type="checkbox" name="flagDocumenti" value="Y" />
									</th>
									<th>Descrizione</th>
									<th>Formato</th>
									<th>Tipologia Doc.</th>
									<th>Enti</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="documento" varStatus="status" items="${documenti}">
									<tr class="${documento.isSimplified eq 'Y' ? 'bg-warning' : ''}">
										<td class="text-center">
											<input type="checkbox" name="documentoEnti[${status.index}].keyDocumento" value="${documento.key}" ${documento.key eq attribute.documentoEnti[status.index].keyDocumento ? "checked" : (attribute.flagPoasSemplificato and documento.isSimplified eq 'Y' ? "checked" : "")} />
										</td>
										<td>
											<span data-toggle="tooltip" title="${documento.descrizione}">
												${fn:length(documento.descrizione) gt 60 ? fn:substring(documento.descrizione, 0, 60).concat('...') : documento.descrizione}
											</span>
											<c:if test="${documento.isSimplified eq 'Y'}">
												<span class="badge badge-warning pull-right">POAS SEMPLIFICATO</span>
											</c:if>
										</td>
										<td><c:out value="${documento.formato.descrizione}" /></td>
										<td class="text-nowrap"><c:out value="${documento.tipologiaDocumento.descrizione}" /></td>
										<td class="text-nowrap w300p">
											<form:select path="documentoEnti[${status.index}].keysEnte" multiple="true" disabled="${documento.key ne attribute.documentoEnti[status.index].keyDocumento}" cssClass="form-control" data-style="w300p input-sm" data-selected-text-format="count" data-actions-box="true" data-select-all-text="Seleziona tutti" data-deselect-all-text="Deseleziona tutti">
												<c:forEach items="${enti}" var="ente">
													<option value="${ente.key}" ${fn:contains(attribute.documentoEnti[status.index].keysEnte, ente.key) ? "selected" : ""}>${ente.descrizioneEstesa}</option>
												</c:forEach>
											</form:select>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/${step-1}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<form:button name="prosegui" class="btn btn-primary btn-lg">Prosegui</form:button>
				</span>
			</div>
		</div>
	</div>
</form:form>