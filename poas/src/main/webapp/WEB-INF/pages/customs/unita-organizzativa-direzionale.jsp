<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertAttribute name="body" />

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_STRUTTURE_DIREZIONALI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="codiceDipartimentoGestionaleFilter" />
	<form:hidden path="codiceFilter" />
	<form:hidden path="descrizioneFilter" />
	<form:hidden path="keyTipologiaStrutturaFilter" />
	<form:hidden path="keyAzioneFilter" />
	<form:hidden path="dataModificaDaFilter" />
	<form:hidden path="dataModificaAFilter" />
	<form:hidden path="key" />
	<form:hidden path="pianoOrganizzativo.key" />
	<input type="hidden" name="operation" value="${empty operation ? 'INSERT' : operation}" />
	<input type="hidden" name="suboperation" value="RELOAD" />
	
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
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="dipartimentoGestionale.codice">Direzione:&nbsp;<strong class="text-danger">(*)</strong></label>
								<c:choose>
									<c:when test="${operation eq 'MODIFY'}">
										<form:select path="dipartimentoGestionale.codice" disabled="${attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA and attribute.tipologiaStruttura.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA ? false : true}"  data-dipartimento-gestionale-cod="${attribute.dipartimentoGestionale.codice}" cssClass="form-control" cssErrorClass="form-control input-error">
											<form:option value="">Seleziona una direzione...</form:option>
											<c:forEach items="${staffs}" var="staff">
												<form:option value="${staff.codice}" title="${staff.descrizioneEstesa}">${staff.descrizioneEstesa}</form:option>
											</c:forEach>
										</form:select>
										<form:hidden path="dipartimentoGestionale.codice" disabled="${attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA and attribute.tipologiaStruttura.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_COMPLESSA}"  />
									</c:when>
									<c:otherwise>
										<form:select path="dipartimentoGestionale.codice" data-dipartimento-gestionale-cod="${attribute.dipartimentoGestionale.codice}" cssClass="form-control" cssErrorClass="form-control input-error">
											<form:option value="">Seleziona una direzione...</form:option>
											<c:forEach items="${staffs}" var="staff">
												<form:option value="${staff.codice}" title="${staff.descrizioneEstesa}">${staff.descrizioneEstesa}</form:option>
											</c:forEach>
										</form:select>
									</c:otherwise>
								</c:choose>
								<form:errors path="dipartimentoGestionale.codice" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="presidioSource.codice">Presidio:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="presidioSource.codice" disabled="${operation eq 'MODIFY'}" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona un presidio...</form:option>
									<form:options items="${presidi}" itemLabel="descrizioneEstesa" itemValue="codice" />
								</form:select>
								<form:hidden path="presidioSource.codice" disabled="${operation eq 'MODIFY' ? false : true}" />
								<form:errors path="presidioSource.codice" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-11 col-lg-11">
							<div class="form-group">
								<label for="unitaOrganizzativaSource.codice">Struttura:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="unitaOrganizzativaSource.codice" disabled="${operation eq 'MODIFY'}" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una struttura...</form:option>
									<c:forEach items="${strutture}" var="struttura">
										<form:option value="${struttura.codice}" data-flag-distretto-afferenza="${struttura.flagDistrettoAfferenza}" title="${struttura.descrizione}">${struttura.descrizioneEstesa}</form:option>
									</c:forEach>
								</form:select>
								<form:hidden path="unitaOrganizzativaSource.codice" disabled="${operation eq 'MODIFY' ? false : true}" />
								<form:hidden path="unitaOrganizzativaSource.flagDistrettoAfferenza" />
								<form:errors path="unitaOrganizzativaSource.codice" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-1 col-lg-1">
							<div class="form-group">
								<label for="progressivo">Prog.:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="progressivo" disabled="true" maxlength="2" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:hidden path="progressivo" />
								<form:errors path="progressivo" cssClass="text-sm-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="descrizione">Denominazione:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="descrizione" disabled='${not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DENOMINAZIONE, attribute.azione.config.codice) and attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA}' data-descrizione="${attribute.descrizione}" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:hidden path="descrizione" disabled='${not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DENOMINAZIONE, attribute.azione.config.codice) and attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA ? false : true}' />
								<form:errors path="descrizione" cssClass="text-error" />
							</div>
						</div>
					</div>
					<c:if test='${attribute.unitaOrganizzativaSource.flagDistrettoAfferenza eq "Y"}'>
						<div class="row">
							<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
								<div class="form-group">
									<label for="indirizzo">Indirizzo:&nbsp;<strong class="text-danger">(*)</strong></label>
									<form:input path="indirizzo" disabled='${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE}' data-descrizione="${attribute.descrizione}" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
									<form:hidden path="indirizzo" disabled='${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE ? false : true}' />
								</div>
							</div>
						</div>
						<div class="row">
							<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
								<div class="form-group">
									<label for="provincia.key">Provincia:&nbsp;<strong class="text-danger">(*)</strong></label>
									<form:select path="provincia.key" disabled='${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE}' cssClass="form-control" cssErrorClass="form-control input-error">
										<form:option value="">Seleziona una provincia...</form:option>
										<form:options items="${province}" itemLabel="descrizione" itemValue="key" />
									</form:select>
									<form:hidden path="provincia.key" disabled='${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE ? false : true}' />
								</div>
							</div>
							<div class="col-xs-12 col-sm-12 col-md-9 col-lg-9">
								<div class="form-group">
									<label for="comune.key">Comune:&nbsp;<strong class="text-danger">(*)</strong></label>
									<form:select path="comune.key" disabled='${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE}' cssClass="form-control" cssErrorClass="form-control input-error">
										<form:option value="">Seleziona un comune...</form:option>
										<form:options items="${comuni}" itemLabel="descrizione" itemValue="key" />
									</form:select>
									<form:hidden path="comune.key" disabled='${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE ? false : true}' />
								</div>
							</div>
						</div>
					</c:if>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="tipologiaStruttura.key">Tipologia Struttura:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="tipologiaStruttura.key" disabled='${(operation eq "MODIFY" and empty param["suboperation"] and attribute.tipologiaStruttura.config.codice eq "TIPO_STRUTTURA_SC" and attribute.unitaOrganizzativeLivello2.size() gt 0) or (attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE)}' cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una tipologia...</form:option>
									<c:forEach items="${tipologieStrutture}" var="tipologiaStruttura">
										<c:if test="${not (ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y' and tipologiaStruttura.config.codice eq 'TIPO_STRUTTURA_SC')}">
											<form:option value="${tipologiaStruttura.key}" data-config-codice="${tipologiaStruttura.config.codice}">${tipologiaStruttura.descrizione}</form:option>
										</c:if>
									</c:forEach>
								</form:select>
								<form:hidden path="tipologiaStruttura.key" disabled='${(operation eq "MODIFY" and empty param["suboperation"] and attribute.tipologiaStruttura.config.codice eq "TIPO_STRUTTURA_SC" and attribute.unitaOrganizzativeLivello2.size() gt 0) or (attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE) ? false : true}' />
								<form:hidden path="tipologiaStruttura.config.codice" />
								<form:errors path="tipologiaStruttura.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-6 col-lg-6">
							<div class="form-group">
								<label for="unitaOrganizzativaRel.unitaOrganizzativaLivello1.key">Struttura Complessa di Afferenza:&nbsp;<strong class="text-danger">(**)</strong></label>
								<form:select path="unitaOrganizzativaRel.unitaOrganizzativaLivello1.key" disabled="${(attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE or attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA) and not empty attribute.tipologiaStruttura.key and (attribute.tipologiaStruttura.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE or attribute.tipologiaStruttura.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE_DISTRETTUALE or attribute.tipologiaStruttura.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_ARTICOLAZIONI) ? false : true}" data-unita-organizzativa-afferente-key="${attribute.unitaOrganizzativaRel.unitaOrganizzativaLivello1.key}" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una struttura...</form:option>
									<c:forEach items="${unitaOrganizzativeAfferenti}" var="unitaOrganizzativaAfferente">
										<form:option value="${unitaOrganizzativaAfferente.key}">${unitaOrganizzativaAfferente.descrizioneEstesa}</form:option>
									</c:forEach>
								</form:select>
 								<form:hidden path="unitaOrganizzativaRel.unitaOrganizzativaLivello1.key" disabled="${(attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE or attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_CAMBIO_AFFERENZA) and not empty attribute.tipologiaStruttura.key and (attribute.tipologiaStruttura.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE or attribute.tipologiaStruttura.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_SEMPLICE_DISTRETTUALE or attribute.tipologiaStruttura.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_STRUTTURA_ARTICOLAZIONI)}" />
 								<form:errors path="unitaOrganizzativaRel.unitaOrganizzativaLivello1.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="flagStaff" class="label-checkbox">Staff:&nbsp;</label>
								<form:checkbox path="flagStaff" value="Y" disabled="true" checked="true" />
								<form:hidden path="flagStaff" value="Y" />
							</div>
						</div>
					</div>
					<c:if test="${ATTRIBUTE_CURRENT_ENTE.tipologiaEnte.config.codice eq ConfigConstants.CONFIG_CODICE_TIPO_ENTE_ASST}">
						<div class="row">
							<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
								<div class="form-group">
									<label for="area.key">Area:&nbsp;<strong class="text-danger">(*)</strong></label>
									<form:select path="area.key" disabled="${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE}" cssClass="form-control" cssErrorClass="form-control input-error">
										<form:option value="">Seleziona un&apos;area...</form:option>
										<form:options items="${aree}" itemLabel="descrizione" itemValue="key" />
									</form:select>
									<form:hidden path="area.key" disabled="${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_ATTIVARE ? false : true}" />
									<form:errors path="area.key" cssClass="text-error" />
								</div>
							</div>
						</div>
					</c:if>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="incarico.key">Incarico:&nbsp;</label>
								<form:select path="incarico.key" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona un incarico...</form:option>
									<form:options items="${incarichi}" itemLabel="descrizione" itemValue="key" />
								</form:select>
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="azione.key">Azione:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="azione.key" cssClass="form-control" cssErrorClass="form-control input-error">
									<c:forEach items="${azioni}" var="azione">
										<form:option value="${azione.key}" data-config-codice="${azione.config.codice}" disabled="${azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE}">${azione.descrizione}</form:option>
									</c:forEach>
								</form:select>
								<form:hidden path="azione.key" disabled="${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE}" />
								<form:hidden path="azione.config.codice" />
								<form:errors path="azione.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label for="dataAttuazione">Data Attivazione:&nbsp;<strong class="text-danger">(*)</strong></label>
							<div class="input-group date">
								<form:input path="dataAttuazione" disabled='${not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DATA_ATTIVAZIONE, attribute.azione.config.codice) or (attribute.flagApprovazioneDataAttuazione eq "Y")}' data-data-attuazione='${attribute.dataAttuazione}' autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:hidden path="dataAttuazione" disabled='${not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DATA_ATTIVAZIONE, attribute.azione.config.codice) or (attribute.flagApprovazioneDataAttuazione eq "Y") ? false : true}' />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataAttuazione" cssClass="text-error" />
							<div class="form-group">
								<label class="checkbox-inline checkbox-inline-flag-data-approvazione" for="flagApprovazioneDataAttuazione">
									<form:checkbox path="flagApprovazioneDataAttuazione" value="Y" disabled="${not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DATA_ATTIVAZIONE, attribute.azione.config.codice)}" data-flag-attivazione-dta='${attribute.flagApprovazioneDataAttuazione}' data-toggle="tooltip" title="Dalla data approvazione POAS" />
									<form:hidden path="flagApprovazioneDataAttuazione" disabled="${not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DATA_ATTIVAZIONE, attribute.azione.config.codice) ? false : true}" />
									dalla data approvazione POAS
								</label>
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label for="dataTermine">Data Termine:&nbsp;<strong class="text-danger">(**)</strong></label>
							<div class="input-group date">
								<form:input path="dataTermine" disabled='${(attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) or (attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE and attribute.flagApprovazioneDataTermine eq "Y")}' autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:hidden path="dataTermine" disabled='${(attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) or (attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE and attribute.flagApprovazioneDataTermine eq "Y") ? false : true}' />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataTermine" cssClass="text-error" />
							<div class="form-group">
								<label class="checkbox-inline checkbox-inline-flag-data-approvazione" for="flagApprovazioneDataTermine">
									<form:checkbox path="flagApprovazioneDataTermine" value="Y" disabled="${attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE}" data-toggle="tooltip" title="Dalla data approvazione POAS" />
									dalla data approvazione POAS
								</label>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="funzioneSource.codice">
									Funzione svolta dalla Struttura:&nbsp;&nbsp;-&nbsp;&nbsp;Abilita&nbsp;&nbsp;
									<input type="checkbox" name="flagFunzione" value="Y" ${attribute.flagFunzione eq "Y" ? "checked" : ""} />
								</label>
								<c:forEach var="unitaOrganizzativaFunzione" varStatus="status" items="${attribute.unitaOrganizzativaFunzioni}">
									<form:hidden path="unitaOrganizzativaFunzioni[${status.index}].funzioneSource.codice" value="${unitaOrganizzativaFunzione.funzioneSource.codice}" />
								</c:forEach>
								<select name="funzioniSourceSelect" multiple="true" ${attribute.flagFunzione eq "Y" ? "" : "disabled"} title="Seleziona una o pi� funzioni..." class="form-control" data-selected-text-format="count">
									<c:forEach var="funzione" items="${funzioni}">
										<c:set var="hasUnitaOrganizzativaFunzione" value="" />
										<c:forEach var="unitaOrganizzativaFunzione" varStatus="status" items="${attribute.unitaOrganizzativaFunzioni}">
											<c:if test="${unitaOrganizzativaFunzione.funzioneSource.codice eq funzione.codice}">
												<c:set var="hasUnitaOrganizzativaFunzione" value="Y" />
											</c:if>
										</c:forEach>
										<option value="${funzione.codice}" ${hasUnitaOrganizzativaFunzione eq "Y" ? "selected" : ""}>${funzione.descrizioneEstesa}</option>
									</c:forEach>
								</select>
							</div>
						</div>
					</div>
					<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) or ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC eq ConfigConstants.CONFIG_CODICE_TIPO_RUOLO_ADMIN_SISTEMA}">
						<div class="row">
							<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
								<div class="form-group">
									<label for="nota">Note:&nbsp;</label>
									<form:textarea path="nota" cols="40" rows="2" cssClass="form-control" />
								</div>
							</div>
						</div>
					</c:if>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="competenza">Competenze (Funzionigramma):&nbsp;</label>
								<form:textarea path="competenza" cols="40" rows="10" cssClass="form-control" />
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_STRUTTURE_DIREZIONALI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)
and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO
and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE
and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime()
and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()
and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified ne 'Y'}">
					<span class="pull-right">
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_STRUTTURE_DIREZIONALI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
					</span>
				</c:if>
			<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)
and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO
and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE
and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime()
and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()
and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified eq 'Y'}">
					<span class="pull-right">
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_STRUTTURE_DIREZIONALI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
					</span>
				</c:if>
			</div>
		</div>
	</div>
</form:form>
<script>
console.log('=== DEBUG ===');
console.log('isSimplified:', '${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.isSimplified}');
console.log('Stato:', '${ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice}');
console.log('Ruolo:', '${ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC}');
console.log('Ruolo Piano:', '${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}');
console.log('Ruolo Admin:', '${fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}');
console.log('=== END DEBUG ===');
</script>
