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

<form:form action='${pageContext.request.contextPath}${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI) ? SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI : (fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI) ? SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI : "")}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}' method="post" role="form" modelAttribute="attribute">
	<form:hidden path="nomeFilter" />
	<form:hidden path="cognomeFilter" />
	<form:hidden path="key" />
	<input type="hidden" name="operation" value="${empty operation ? 'INSERT' : operation}" />
	
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default">
				<div class="panel-heading">
					<c:choose>
						<c:when test="${operation eq 'MODIFY'}">
							<strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Modifica</strong>
						</c:when>
						<c:otherwise>
							<strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Nuovo</strong>
						</c:otherwise>
					</c:choose>
					<span class="hidden-xs hidden-sm pull-right"><strong class="text-danger">(*) campo obbligatorio</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="nome">Nome:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="nome" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="nome" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
							<div class="form-group">
								<label for="cognome">Cognome:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="cognome" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="cognome" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="telefono">Telefono:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="telefono" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="telefono" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
							<div class="form-group">
								<label for="email">Email:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="email" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="email" cssClass="text-error" />
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<c:if test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI)}'>
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				</c:if>
				<c:if test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI)}'>
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				</c:if>
				
				<span class="pull-right">
					<c:if test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI) and fn:contains(ConfigConstants.CONFIG_RUOLI_CONTATTI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
					</c:if>
					<c:if test='${fn:contains(ATTRIBUTE_CURRENT_URL, SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI) and fn:contains(ConfigConstants.CONFIG_RUOLI_CONTATTI_MONITORAGGIO_COPERTURA, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_RIFERIMENTI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
					</c:if>
				</span>
			</div>
		</div>
	</div>
</form:form>