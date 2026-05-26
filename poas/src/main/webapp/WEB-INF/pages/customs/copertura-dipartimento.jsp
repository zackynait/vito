<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:set var="jsRiepilogo"><tiles:getAsString name="js-riepilogo" ignore="true" /></c:set>
<script type="text/javascript" src='<spring:url value="${jsRiepilogo}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>

<tiles:insertAttribute name="body-riepilogo" />

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_DIPARTIMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="codiceFilter" />
	<form:hidden path="descrizioneFilter" />
	<form:hidden path="keyDirezioneFilter" />
	<form:hidden path="keyTipologiaCoperturaFilter" />
	<form:hidden path="flagTipologiaCoperturaFilter" />
	<form:hidden path="key" />
	<form:hidden path="categoria.config.codice" />
	<input type="hidden" name="operation" value="${operation}" />
	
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
					<span class="hidden-xs hidden-sm pull-right"><strong class="text-danger">(*) campo obbligatorio, (**) campo obbligatorio se richiesto</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Codice:&nbsp;</label>
								<c:out value="${attribute.codice}" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-9 col-lg-9">
							<div class="form-group">
								<label class="wmaxperc">Denominazione:&nbsp;</label>
								<c:out value="${attribute.descrizione}" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Tipologia Dipartimento:&nbsp;</label>
								<c:choose>
									<c:when test='${attribute.categoria.config.codice eq "CATEGORIA_DIP_GEST"}'>
										Dipartimento Gestionale
									</c:when>
									<c:when test='${attribute.categoria.config.codice eq "CATEGORIA_DIP_FUN_AZ"}'>
										Dipartimento Funzionale Aziendale
									</c:when>
									<c:otherwise>-</c:otherwise>
								</c:choose>
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Direzione:&nbsp;</label>
								<c:out value="${attribute.direzione.descrizione}" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Data Attuazione:&nbsp;</label>
								<c:out value="${attribute.dataAttuazione}" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="wmaxperc">Data Termine:&nbsp;</label>
								<c:choose>
									<c:when test="${not empty attribute.dataTermine}">
										<c:out value="${attribute.dataTermine}" />
									</c:when>
									<c:otherwise>-</c:otherwise>
								</c:choose>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="tipologiaCopertura">Tipologia Copertura:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="tipologiaCopertura.key" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una tipologia...</form:option>
									<c:forEach items="${tipologieCoperture}" var="tipologiaCopertura">
										<option value="${tipologiaCopertura.key}" data-flag-titolare-attivo="${tipologiaCopertura.flagTitolareAttivo}" ${tipologiaCopertura.key eq attribute.tipologiaCopertura.key ? "selected" : ""}>${tipologiaCopertura.descrizione}</option>
									</c:forEach>
								</form:select>
								<form:hidden path="tipologiaCopertura.flagTitolareAttivo" />
								<form:errors path="tipologiaCopertura.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="nominativoTitolare">Nominativo:&nbsp;<strong class="text-danger">(**)</strong></label>
								<form:input path="nominativoTitolare" disabled='${empty attribute.tipologiaCopertura.flagTitolareAttivo or attribute.tipologiaCopertura.flagTitolareAttivo eq "N"}' autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="nominativoTitolare" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="codiceFiscaleTitolare">Codice Fiscale:&nbsp;<strong class="text-danger">(**)</strong></label>
								<form:input path="codiceFiscaleTitolare" disabled='${empty attribute.tipologiaCopertura.flagTitolareAttivo or attribute.tipologiaCopertura.flagTitolareAttivo eq "N"}' maxlength="16" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="codiceFiscaleTitolare" cssClass="text-error" />
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_DIPARTIMENTI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<c:if test='${fn:contains(ConfigConstants.CONFIG_RUOLI_MONITORAGGIO_COPERTURA, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_RILEVAZIONE.flagCoperturaStatoAttivo eq "Y" and ATTRIBUTE_CURRENT_RILEVAZIONE.pianoOrganizzativo.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE}'>
					<span class="pull-right">
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_COPERTURE_DIPARTIMENTI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
					</span>
				</c:if>
			</div>
		</div>
	</div>
</form:form>