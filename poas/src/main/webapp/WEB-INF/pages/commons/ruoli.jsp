<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
		<span class="h2">Ruoli</span>
	</div>
</div>

<hr/>

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RUOLI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default panel-with-table">
				<div class="panel-heading">
					<strong>Ruoli - Elenco</strong>
				</div>
				<div class="panel-body">
					<div class="table-responsive">
						<table class="table table-bordered table-striped">
							<thead class="header-color">
								<tr>
									<th class="text-center w50p">&nbsp;</th>
									<th>Descrizione</th>
									<th>Ente</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty utenteRuoli}">
										<tr><td class="text-center">Nessun ruolo trovato.</td></tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="utenteRuolo" items="${utenteRuoli}">
											<tr>
												<td class="text-center w50p">
													<form:radiobutton path="key" value="${utenteRuolo.key}" />
												</td>
												<td><c:out value="${utenteRuolo.ruolo.descrizione}" /></td>
												<td>
													<c:choose>
														<c:when test="${utenteRuolo.ruolo.tipologiaRuolo.flagAmministrativo eq 'E'}">
															<c:out value="${utenteRuolo.codiceEnte}" />
														</c:when>
														<c:otherwise>
															-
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
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_WELCOME}" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RUOLI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="conferma" class="btn btn-primary btn-lg" role="button">Conferma</a>
				</span>
			</div>
		</div>
	</div>
</form:form>