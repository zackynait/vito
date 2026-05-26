<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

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

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_STATI}${SpringConstants.REQUEST_MAPPING_LOAD}" enctype="multipart/form-data" method="post" role="form" modelAttribute="attribute">
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default">
				<div class="panel-heading">
					<strong><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /></strong>
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio, (**) campo obbligatorio se richiesto</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="keyStatoIniziale">Stato Iniziale:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="keyStatoIniziale" cssClass="form-control">
									<form:option value="">Seleziona uno stato...</form:option>
									<form:options items="${statiIniziali}" itemValue="key" itemLabel="descrizione" />
								</form:select>
								<form:errors path="keyStatoIniziale" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="keyTipologiaEnte">Tipologia Ente:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="keyTipologiaEnte" cssClass="form-control">
									<form:option value="">Seleziona una tipologia ente...</form:option>
									<form:options items="${tipologieEnti}" itemValue="key" itemLabel="descrizione" />
								</form:select>
								<form:errors path="keyTipologiaEnte" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="keysEnte">Ente:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="keysEnte" multiple="true" cssClass="form-control" data-selected-text-format="count" data-actions-box="true" data-select-all-text="Seleziona tutti" data-deselect-all-text="Deseleziona tutti">
									<form:options items="${enti}" itemValue="key" itemLabel="descrizioneEstesa" />
								</form:select>
								<form:errors path="keysEnte" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="keyStatoFinale">Stato Finale:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="keyStatoFinale" cssClass="form-control">
									<form:option value="">Seleziona uno stato...</form:option>
									<c:forEach items="${statiFinali}" var="statoFinale">
										<form:option value="${statoFinale.key}" data-codice-config="${statoFinale.config.codice}">${statoFinale.descrizione}</form:option>
									</c:forEach>
								</form:select>
								<form:errors path="keyStatoFinale" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">	
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label for="dataApprovazione">Data Approvazione:&nbsp;<strong class="text-danger">(**)</strong></label>
							<div class="input-group date">
								<form:input path="dataApprovazione" disabled="${empty statiFinali or empty attribute.keyStatoFinale}"  autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataApprovazione" cssClass="text-error" />
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="numeroDelibera">Numero Delibera:&nbsp;<strong class="text-danger">(**)</strong></label>
								<form:input path="numeroDelibera" disabled="${empty statiFinali or empty attribute.keyStatoFinale}" maxlength="50" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="numeroDelibera" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
							<div class="form-group">
								<label for="documentoDelibera">Delibera:&nbsp;<strong class="text-danger">(**)</strong></label>
								<form:input type="file" path="documentoDelibera" data-disabled="${empty statiFinali or empty attribute.keyStatoFinale}" cssClass="filestyle" cssErrorClass="form-control input-error filestyle" data-input="true" data-buttonText="Scegli..." data-placeholder="Nessun documento selezionato" />
								<form:errors path="documentoDelibera" cssClass="text-error" />
							</div>
						</div>
					</div>
				</div>
			</div>
										
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_STATI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
				</span>
			</div>
		</div>
	</div>
</form:form>