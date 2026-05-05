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
	<form:hidden path="flagPoasSemplificato" />
</form:form>

<form:form id="nextForm" action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/${attribute.scelta eq 1 ? step+1 : step+2}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="scelta" />
	<form:hidden path="flagPoasSemplificato" />
	
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default">
				<div class="panel-heading">
					<strong>Nuovo Piano di Organizzazione - Step <c:out value="${step}" /> - Seleziona il Periodo</strong>
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<c:if test="${attribute.scelta eq 1}">
							<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
								<div class="form-group">
									<label class="control-label" for="periodoDa">Periodo Da:&nbsp;<strong class="text-danger">(*)</strong></label>
									<form:input path="periodoDa" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
									<form:errors path="periodoDa" cssClass="text-error" />
								</div>
							</div>
							<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
								<div class="form-group">
									<label class="control-label" for="periodoA">Periodo A:&nbsp;<strong class="text-danger">(*)</strong></label>
									<form:input path="periodoA" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
									<form:errors path="periodoA" cssClass="text-error" />
								</div>
							</div>
						</c:if>
						<c:if test="${attribute.scelta eq 2}">
							<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
								<div class="form-group">
									<label class="control-label" for="periodo">Periodo:&nbsp;<strong class="text-danger">(*)</strong></label>
									<form:select path="keyTempo" cssClass="form-control" cssErrorClass="form-control input-error">
										<form:option value="">Seleziona un periodo...</form:option>
										<form:options items="${tempi}" itemValue="key" itemLabel="descrizione" />
									</form:select>
									<form:errors path="keyTempo" cssClass="text-error" />
								</div>
							</div>
						</c:if>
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