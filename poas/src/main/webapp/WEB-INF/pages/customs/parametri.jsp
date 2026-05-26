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

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PARAMETRI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
									<th>Descrizione</th>
									<th>Valore</th>
									<th>Tipo</th>
									<th class="text-center">Azioni</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty parametri}">
										<tr><td class="text-center" colspan="8">Nessun parametro trovato.</td></tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="parametro" items="${parametri}">
											<tr data-parametro-key="<c:out value="${parametro.key}" />">
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="${parametro.descrizione}">
														${fn:length(parametro.descrizione) gt 70 ? fn:substring(parametro.descrizione, 0, 70).concat('...') : parametro.descrizione}
													</span>
												</td>
												<td class="text-nowrap"><c:out value="${parametro.valore}" /></td>
												<td class="text-nowrap">
													<c:if test="${parametro.tipo eq 'DATE'}"></c:if>
													<c:if test="${parametro.tipo eq 'INTEGER'}">INTERO</c:if>
													<c:if test="${parametro.tipo eq 'VARCHAR'}">STRINGA</c:if>
												</td>
												<td class="text-center w50p">
													<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PARAMETRI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modifica" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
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