<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<span class="h2"><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /></span>
	</div>
</div>

<hr/>

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_REPORTISTICA_CONTEGGIO_STRUTTURE}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default">
				<div class="panel-heading">
					<strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /> - Parametri</strong>
					<span class="hidden-xs hidden-sm pull-right"><strong class="text-danger">(*) campo obbligatorio, (**) campo obbligatorio se richiesto</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="keyTipologiaAggregazioneFilter">Tipologia Aggregazione:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="keyTipologiaAggregazioneFilter" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una tipologia...</form:option>
									<c:forEach items="${tipologieAggregazione}" var="tipologiaAggregazione">
										<form:option value="${tipologiaAggregazione.key}" data-codice="${tipologiaAggregazione.codice}">${tipologiaAggregazione.descrizione}</form:option>
									</c:forEach>
								</form:select>
								<form:hidden path="codiceTipologiaAggregazioneFilter" />
								<form:errors path="keyTipologiaAggregazioneFilter" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="keyTempoFilter">Periodo:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="keyTempoFilter" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona un periodo...</form:option>
									<form:options items="${tempi}" itemValue="key" itemLabel="descrizione" />
								</form:select>
								<form:errors path="keyTempoFilter" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-6 col-md-6">
							<div class="form-group">
								<label for="keyEnteFilter">Ente:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="keyEnteFilter" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona un ente...</form:option>
									<form:options items="${enti}" itemValue="key" itemLabel="descrizioneEstesa" />
								</form:select>
								<form:errors path="keyEnteFilter" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="keyVersioneFilter">Versione:&nbsp;<strong class="text-danger">(**)</strong></label>
								<form:select path="keyVersioneFilter" disabled='${(attribute.codiceTipologiaAggregazioneFilter ne "AGG_ENTE") or (attribute.codiceTipologiaAggregazioneFilter eq "AGG_ENTE" and (empty attribute.keyEnteFilter or attribute.keyEnteFilter eq "ALL")) or (attribute.keyTempoFilter eq "UPV")}' cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una versione...</form:option>
									<form:options items="${versioni}" itemValue="key" itemLabel="descrizione" />
								</form:select>
								<form:errors path="keyVersioneFilter" cssClass="text-error" />
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_WELCOME}" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_REPORTISTICA_CONTEGGIO_STRUTTURE}${SpringConstants.REQUEST_MAPPING_LOAD}" id="pulisci" class="btn btn-default btn-lg" role="button">Annulla Filtri</a>
					&nbsp;<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_REPORTISTICA_CONTEGGIO_STRUTTURE}${SpringConstants.REQUEST_MAPPING_EXPORT}" id="export" class="btn btn-primary btn-lg" role="button">Esporta</a>
				</span>
			</div>
		</div>
	</div>
</form:form>