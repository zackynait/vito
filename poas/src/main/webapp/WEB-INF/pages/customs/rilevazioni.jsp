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

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="key" />
	<input type="hidden" name="operation" value="" />
	
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default panel-with-table">
				<div class="panel-heading"><strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Elenco</strong></div>
				<div class="panel-body">
					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<thead class="header-color">
								<tr>
									<th>Data Rilevazione</th>
									<th>Descrizione</th>
									<th>Data Scadenza</th>
									<th class="text-center" colspan="2">Azioni</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty rilevazioni}">
										<tr><td class="text-center" colspan="8">Nessuna rilevazione trovata.</td></tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="rilevazione" items="${rilevazioni}">
											<tr data-rilevazione-key="${rilevazione.key}">
												<td class="text-nowrap"><c:out value="${rilevazione.dataRilevazione}" /></td>
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="${rilevazione.descrizione}">
														${fn:length(rilevazione.descrizione) gt 70 ? fn:substring(rilevazione.descrizione, 0, 70).concat('...') : rilevazione.descrizione}
													</span>
												</td>
												<td class="text-nowrap"><c:out value="${rilevazione.dataScadenza}" /></td>
												<td class="text-center w50p">
													<c:choose>
														<c:when test='${rilevazione.flagUltimaRilevazione eq "Y"}'>
															<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modifica" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
														</c:when>
														<c:otherwise>
															<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="visualizza" data-toggle="tooltip" title="Visualizza"><span class="fas fa-file"></span></a>
														</c:otherwise>
													</c:choose>
												</td>
												<td class="text-center w50p">
													<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="elimina" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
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
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="nuovo" class="btn btn-default btn-lg" role="button">Nuovo</a>
				</span>
			</div>
		</div>
	</div>
</form:form>