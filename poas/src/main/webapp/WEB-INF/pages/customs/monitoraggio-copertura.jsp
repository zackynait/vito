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

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="key" />
	<form:hidden path="pianoOrganizzativo.key" />
	<form:hidden path="rilevazione.key" />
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
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2">
							<div class="form-group">
								<label for="pianoOrganizzativo.tempo.descrizione">Periodo&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="pianoOrganizzativo.tempo.descrizione" disabled="true" autocomplete="off" cssClass="form-control" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-10 col-lg-10">
							<div class="form-group">
								<label for="pianoOrganizzativo.ente.codice">Ente&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="pianoOrganizzativo.ente.descrizioneEstesa" disabled="true" autocomplete="off" cssClass="form-control" />
							</div>
						</div>
					</div>	
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2">
							<label for="rilevazione.dataRilevazione">Data Rilevazione&nbsp;<strong class="text-danger">(*)</strong></label>
							<div class="input-group date">
								<form:input path="rilevazione.dataRilevazione" disabled="true" autocomplete="off" cssClass="form-control" />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2">
							<label for="dataScadenza">Data Scadenza&nbsp;<strong class="text-danger">(*)</strong></label>
							<div class="input-group date">
								<form:input path="dataScadenza" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataScadenza" cssClass="text-error" />
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label for="statoRilevazione.key">Stato&nbsp;<strong class="text-danger">(*)</strong></label>
							<form:select path="statoRilevazione.key" disabled='${attribute.flagMonitoraggioStatoAttivo ne "Y"}' cssClass="form-control" cssErrorClass="form-control input-error">
								<form:option value="">Seleziona uno stato...</form:option>
								<form:options items="${statoRilevazioni}" itemValue="key" itemLabel="descrizione" />
							</form:select>
							<form:hidden path="statoRilevazione.key" disabled='${attribute.flagMonitoraggioStatoAttivo eq "Y"}' />
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a id="indietro" href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<a id="salva" href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_RILEVAZIONI_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_MANAGE}" class="btn btn-primary btn-lg" role="button">Salva</a>
				</span>
			</div>
		</div>
	</div>
</form:form>