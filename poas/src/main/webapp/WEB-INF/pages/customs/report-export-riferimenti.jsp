<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<span class="h2"><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /></span>
	</div>
</div>

<hr/>

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_REPORTISTICA_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
							<c:if test="${not empty ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC and fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
								<div class="row">
									<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
										<div class="form-group">
											<label for="keyEnteFilter">Ente:</label>
											<form:select path="keyEnteFilter" cssClass="form-control">
												<form:option value="">Seleziona un ente...</form:option>
												<form:options items="${enti}" itemValue="key" itemLabel="descrizioneEstesa" />
											</form:select>
										</div>
									</div>
								</div>
							</c:if>
							<div class="row">
								<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
									<div class="form-group">
										<label for="nomeFilter">Nome:</label>
										<form:input path="nomeFilter" cssClass="form-control" />
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-5 col-lg-5">
									<div class="form-group">
										<label for="cognomeFilter">Cognome:</label>
										<form:input path="cognomeFilter" cssClass="form-control" />
									</div>
								</div>
								<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2 col-md-offset-2 col-lg-offset-2">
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
									<th>Ente</th>
									<th>Nome</th>
									<th>Cognome</th>
									<th>Telefono</th>
									<th>Email</th>
									<th>Tipologia Contatto</th>
								</tr>
							</thead>
							<tbody>
								<c:choose>
									<c:when test="${empty contatti}">
										<tr><td class="text-center" colspan="6" />Nessun contatto trovato.</td></tr>
									</c:when>
									<c:otherwise>
										<c:forEach var="contatto" items="${contatti}">
											<tr data-contatto-key="${contatto.key}">
												<td class="text-nowrap">
													<span data-toggle="tooltip" title="${contatto.ente.descrizione}">
														<c:out value="${contatto.ente.codice}" />
													</span>
												</td>
												<td class="text-nowrap"><c:out value="${contatto.nome}" /></td>
												<td class="text-nowrap"><c:out value="${contatto.cognome}" /></td>
												<td class="text-nowrap"><c:out value="${contatto.telefono}" /></td>
												<td class="text-nowrap"><c:out value="${contatto.email}" /></td>
												<td class="text-nowrap"><c:out value="${contatto.tipologiaContatto.descrizione}" /></td>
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
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_REPORTISTICA_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_EXPORT}" id="export" class="btn btn-primary btn-lg" role="button">Esporta</a>
				</span>
			</div>
		</div>
	</div>
</form:form>