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
	<form:hidden path="flagPoasSemplificato" />
</form:form>

<form:form id="nextForm" action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/${step+1}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="scelta" />
	<form:hidden path="periodoDa" />
	<form:hidden path="periodoA" />
	<form:hidden path="keyTempo" />
	<form:hidden path="dataInizioValidita" />
	<form:hidden path="dataFineValidita" />
	<form:hidden path="flagPoasSemplificato" />

	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default">
				<div class="panel-heading">
					<strong>Nuovo Piano di Organizzazione - Step <c:out value="${step}" /> - Inserisci Date di Protocollazione</strong>
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<c:if test="${attribute.scelta eq 1}">
							<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
								<label class="control-label" for="dataInizioValidita">Data Inizio Validit&agrave;:&nbsp;<strong class="text-danger">(*)</strong></label>
								<div class="input-group date">
									<form:input path="dataInizioValidita" disabled="true" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
									<div class="input-group-addon">
										<span class="fas fa-calendar-alt"></span>
									</div>
								</div>
								<form:errors path="dataInizioValidita" cssClass="text-error" />
							</div>
							<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
								<label class="control-label" for="dataFineValidita">Data Fine Validit&agrave;:&nbsp;<strong class="text-danger">(*)</strong></label>
								<div class="input-group date">
									<form:input path="dataFineValidita" disabled="true" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
									<div class="input-group-addon">
										<span class="fas fa-calendar-alt"></span>
									</div>
								</div>
								<form:errors path="dataFineValidita" cssClass="text-error" />
							</div>
						</c:if>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label class="control-label" for="dataInizioProtocollazione">Data Inizio Protocollazione:&nbsp;<strong class="text-danger">(*)</strong></label>
							<div class="input-group date">
								<c:if test="${attribute.flagPoasSemplificato}">
									<form:input path="dataInizioProtocollazione" disabled="true" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								</c:if>
								<c:if test="${not attribute.flagPoasSemplificato}">
									<form:input path="dataInizioProtocollazione" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								</c:if>							
									<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataInizioProtocollazione" cssClass="text-error" />
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label class="control-label" for="dataFineProtocollazione">Data Fine Protocollazione:&nbsp;<strong class="text-danger">(*)</strong></label>
							<div class="input-group date">
								<form:input path="dataFineProtocollazione" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataFineProtocollazione" cssClass="text-error" />
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/${attribute.scelta eq 1 ? step-1 : step-2}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<form:button name="prosegui" class="btn btn-primary btn-lg">Prosegui</form:button>
				</span>
			</div>
		</div>
	</div>
</form:form>