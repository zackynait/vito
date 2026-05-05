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

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="descrizioneFilter" />
	<form:hidden path="keyFormatoFilter" />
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
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio, (**) campo obbligatorio se richiesto</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-8 col-lg-8">
							<div class="form-group">
								<label for="descrizione">Descrizione:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="descrizione" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="descrizione" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-4 col-lg-4">
							<div class="form-group">
								<label for="nome">Nome:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="nome" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="nome" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="tipologiaCaricamento.key">Tipologia Caricamento:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="tipologiaCaricamento.key" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una tipologia...</form:option>
									<c:forEach items="${tipologieCaricamenti}" var="tipologiaCaricamento">
										<form:option value="${tipologiaCaricamento.key}" data-codice-config="${tipologiaCaricamento.config.codice}">${tipologiaCaricamento.descrizione}</form:option>
									</c:forEach>
								</form:select>
								<form:hidden path="tipologiaCaricamento.config.codice" />
								<form:errors path="tipologiaCaricamento.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-9 col-lg-9">
							<div class="form-group">
								<label for="documentoDaPrecaricare.key">Documento da Pre-Caricare:&nbsp;<strong class="text-danger">(**)</strong></label>
								<form:select path="documentoDaPrecaricare.key" disabled='${empty attribute.tipologiaCaricamento.key or attribute.tipologiaCaricamento.config.codice ne "TIPO_CARICAMENTO_PRE_CARICATO"}' cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una tipologia...</form:option>
									<form:options items="${documenti}" itemValue="key" itemLabel="descrizione" />
								</form:select>
								<form:errors path="documentoDaPrecaricare.key" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="tipologiaDocumento.key">Tipologia Documento:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="tipologiaDocumento.key" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una tipologia...</form:option>
									<c:forEach items="${tipologieDocumenti}" var="tipologiaDocumento">
										<form:option value="${tipologiaDocumento.key}" data-codice-config="${tipologiaDocumento.config.codice}">${tipologiaDocumento.descrizione}</form:option>
									</c:forEach>
								</form:select>
								<form:hidden path="tipologiaDocumento.config.codice" />
								<form:errors path="tipologiaDocumento.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="formato.key">Formato:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="formato.key" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona un formato...</form:option>
									<form:options items="${formati}" itemValue="key" itemLabel="descrizione" />
								</form:select>
								<form:errors path="formato.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="flagInvio">da Inviare?&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="flagInvio" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">-</form:option>
									<form:option value="Y">Si</form:option>
									<form:option value="N">No</form:option>
								</form:select>
								<form:errors path="flagInvio" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="flagObbligatorio">Obbligatorio?&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="flagObbligatorio" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">-</form:option>
									<form:option value="Y">Si</form:option>
									<form:option value="N">No</form:option>
								</form:select>
								<form:errors path="flagObbligatorio" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="isSimplified">necessario per il POAS Semplificato?&nbsp;</label>
								<form:select path="isSimplified" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="Y">Si</form:option>
									<form:option value="N">No</form:option>
								</form:select>
								<form:errors path="isSimplified" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-1 col-lg-1">
							<div class="form-group">
								<label for="ordine">Ordine:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="ordine" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="ordine" cssClass="text-sm-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3 col-md-offset-2 col-lg-offset-2">
							<label for="dataInizioValidita">Data Inizio Validit&agrave;:&nbsp;<strong class="text-danger">(*)</strong></label>
							<div class="input-group date">
								<form:input path="dataInizioValidita" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataInizioValidita" cssClass="text-error" />
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label for="dataFineValidita">Data Fine Validit&agrave;:&nbsp;<strong class="text-danger">(*)</strong></label>
							<div class="input-group date">
								<form:input path="dataFineValidita" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataFineValidita" cssClass="text-error" />
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a id="indietro" href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<a id="salva" href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DOCUMENTI}${SpringConstants.REQUEST_MAPPING_MANAGE}" class="btn btn-primary btn-lg" role="button">Salva</a>
				</span>
			</div>
		</div>
	</div>
</form:form>