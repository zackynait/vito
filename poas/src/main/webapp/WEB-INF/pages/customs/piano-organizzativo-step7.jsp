<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<span class="h2"><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /></span>
	</div>
</div>

<hr/>

<tiles:insertAttribute name="steps" />

<form:form id="nextForm" action="#" method="post" role="form" modelAttribute="attribute">
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<c:if test="${!stepError}">
				<div class="panel panel-default panel-with-table">
					<div class="panel-heading">
						<strong>Nuovo Piano di Organizzazione - Step <c:out value="${step}" /> - Esito</strong>
					</div>
					<div class="panel-body">
						<div class="table-responsive">
							<table class="table table-bordered table-striped">
								<thead class="header-color">
									<tr>
										<th>Ente</th>
										<th>Esito</th>
									</tr>
								</thead>
								<tbody>
									<c:choose>
										<c:when test="${empty esecuzioni}">
											<tr><td class="text-center" colspan="2">Nessuna esecuzione disponibile.</td></tr>
										</c:when>
										<c:otherwise>
											<c:forEach var="esecuzione" items="${esecuzioni}">
												<tr>
													<td class='${esecuzione.risultato.priorita eq -1 ? "danger" : ""}'><c:out value="${esecuzione.ente.descrizioneEstesa}" /></td>
													<td class='w200p ${esecuzione.risultato.priorita eq -1 ? "danger" : ""}'><c:out value="${esecuzione.risultato.descrizione}" /></td>
												</tr>
											</c:forEach>										
										</c:otherwise>
									</c:choose>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</c:if>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" class="btn btn-default btn-lg" role="button">Torna all&apos;Elenco</a>
				<span class="pull-right">
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/1" id="nuovo" class="btn btn-default btn-lg" role="button">Nuovo</a>
				</span>
			</div>
		</div>
	</div>
</form:form>