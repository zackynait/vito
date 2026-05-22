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
	<c:forEach var="documentoEnte" varStatus="status" items="${attribute.documentoEnti}">
		<c:if test='${not empty documentoEnte.keyDocumento}'>
			<form:hidden path="documentoEnti[${status.index}].keyDocumento" value="${documentoEnte.keyDocumento}" />
			<c:forEach var="keyEnte" items="${documentoEnte.keysEnte}">
				<form:hidden path="documentoEnti[${status.index}].keysEnte" value="${keyEnte}" />
			</c:forEach>
		</c:if>
	</c:forEach>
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
					<strong>Nuovo Piano di Organizzazione - Step <c:out value="${step}" /> - Riepilogo</strong>
				</div>
				<div class="panel-body">
					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<tbody>
								<tr>
									<th class="w200p">Scelta</th>
									<td>
										<c:if test="${attribute.scelta eq 1}">Crea prima versione su nuovo periodo</c:if>
										<c:if test="${attribute.scelta eq 2}">Crea nuova versione su periodo esistente</c:if>
									</td>
								</tr>
								<tr>
									<th class="w200p">Periodo</th>
									<td>
										<c:if test="${attribute.scelta eq 1}">
											<c:out value="${attribute.periodoDa}" /> - <c:out value="${attribute.periodoA}" />
										</c:if>
										<c:if test="${attribute.scelta eq 2}">
											<c:forEach var="tempo" items="${tempi}">
												<c:if test="${tempo.key eq attribute.keyTempo}">
													<c:out value="${tempo.periodoDa}" /> - <c:out value="${tempo.periodoA}" />
												</c:if>
											</c:forEach>
										</c:if>
									</td>
								</tr>
								<c:if test="${attribute.scelta eq 1}">
									<tr>
										<th>Data Inizio Validit&agrave;</th>
										<td><c:out value="${attribute.dataInizioValidita}" /></td>
									</tr>
									<tr>
										<th>Data Fine Validit&agrave;</th>
										<td><c:out value="${attribute.dataFineValidita}" /></td>
									</tr>
								</c:if>
								<c:if test="${not attribute.flagPoasSemplificato}">
								<tr>
									<th>Data Inizio Protocollazione</th>
									<td><c:out value="${attribute.dataInizioProtocollazione}" /></td>
								</tr>
								<tr>
									<th>Data Fine Protocollazione</th>
									<td><c:out value="${attribute.dataFineProtocollazione}" /></td>
								</tr>
								</c:if>
								<tr>
									<th>POAS semplificato</th>
									<td>
										<c:if test="${attribute.flagPoasSemplificato}">Si</c:if>
										<c:if test="${not attribute.flagPoasSemplificato}">No</c:if>
									</td>
								</tr>
							</tbody>
						</table>
					</div>
					
					<hr />
					
					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<thead class="header-color">
								<tr>
									<th>Documento</th>
									<th>Enti</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="documentoEnte" varStatus="status" items="${attribute.documentoEnti}">
									<c:if test='${not empty documentoEnte.keyDocumento}'>
										<tr>
											<td>
												<c:forEach var="documento" items="${documenti}">
													<c:if test="${documento.key eq documentoEnte.keyDocumento}">
														<c:out value='${documento.descrizione}' />
													</c:if>
												</c:forEach>
												<form:hidden path="documentoEnti[${status.index}].keyDocumento" value="${documentoEnte.keyDocumento}" />
											</td>
											<td>
												<c:set var="elencoEnti" />
												
												<c:forEach var="ente" items="${enti}">
													<c:if test='${fn:contains(documentoEnte.keysEnte, ente.key)}'>
														<c:set var="elencoEnti" value="${elencoEnti} ${ente.codice}" />
														<form:hidden path="documentoEnti[${status.index}].keysEnte" value="${ente.key}" />
													</c:if>
												</c:forEach>
												
												<a href="javascript:void(0);"><span data-toggle="tooltip" title="${elencoEnti}">Visualizza enti</span></a>
											</td>
										</tr>
									</c:if>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/${step-1}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<form:button name="conferma" class="btn btn-primary btn-lg">Conferma</form:button>
				</span>
			</div>
		</div>
	</div>
</form:form>