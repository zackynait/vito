<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="jsRiepilogo"><tiles:getAsString name="js-riepilogo" ignore="true" /></c:set>
<script type="text/javascript" src='<spring:url value="${jsRiepilogo}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>

<tiles:insertAttribute name="body-riepilogo" />

<c:if test="${not empty ATTRIBUTE_CURRENT_ENTE and (fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI) or fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI))}">
	<form:form action='${pageContext.request.contextPath}${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI) ? SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI : (fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI) ? SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI : "")}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}' method="post" role="form" modelAttribute="attribute">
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
									<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
										<div class="form-group">
											<label for="nomeFilter">Nome:</label>
											<form:input path="nomeFilter" autocomplete="off" cssClass="form-control" />
										</div>
									</div>
									<div class="col-xs-12 col-sm-12 col-md-5 col-lg-5">
										<div class="form-group">
											<label for="cognomeFilter">Cognome:</label>
											<form:input path="cognomeFilter" autocomplete="off" cssClass="form-control" />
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
										<c:choose>
											<c:when test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI) and fn:contains(ConfigConstants.CONFIG_RUOLI_CONTATTI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}'>
												<th class="text-center" colspan="2">Azioni</th>
											</c:when>
											<c:when test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI) and fn:contains(ConfigConstants.CONFIG_RUOLI_CONTATTI_MONITORAGGIO_COPERTURA, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}'>
												<th class="text-center" colspan="2">Azioni</th>
											</c:when>
											<c:otherwise>
												<th class="text-center">Azioni</th>
											</c:otherwise>
										</c:choose>
									</tr>
								</thead>
								<tbody>
									<c:choose>
										<c:when test="${empty contatti}">
											<tr><td class="text-center" colspan="7">Nessun contatto trovato.</td></tr>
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
													<c:choose>
														<c:when test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI) and fn:contains(ConfigConstants.CONFIG_RUOLI_CONTATTI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_ENTE.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
															<td class="text-center w50p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modifica" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
															</td>
															<td class="text-center w50p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="elimina" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
															</td>
														</c:when>
														<c:when test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI) and fn:contains(ConfigConstants.CONFIG_RUOLI_CONTATTI_MONITORAGGIO_COPERTURA, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_ENTE.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
															<td class="text-center w50p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="modifica" data-toggle="tooltip" title="Modifica"><span class="fas fa-pen"></span></a>
															</td>
															<td class="text-center w50p">
																<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="elimina" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
															</td>
														</c:when>
														<c:otherwise>
															<td class="text-center w50p">
																<c:if test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI)}'>
																	<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="visualizza" data-toggle="tooltip" title="Visualizza"><span class="fas fa-file"></span></a>
																</c:if>
																<c:if test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI)}'>
																	<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="visualizza" data-toggle="tooltip" title="Visualizza"><span class="fas fa-file"></span></a>
																</c:if>
															</td>
														</c:otherwise>
													</c:choose>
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
						<c:if test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI) and fn:contains(ConfigConstants.CONFIG_RUOLI_CONTATTI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_ENTE.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
							<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="nuovo" class="btn btn-default btn-lg" role="button">Nuovo</a>
						</c:if>
						<c:if test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI) and fn:contains(ConfigConstants.CONFIG_RUOLI_CONTATTI_MONITORAGGIO_COPERTURA, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_ENTE.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
							<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" id="nuovo" class="btn btn-default btn-lg" role="button">Nuovo</a>
						</c:if>
					</span>
				</div>
			</div>
		</div>
	</form:form>
</c:if>