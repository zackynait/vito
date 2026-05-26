<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertAttribute name="body" />

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
	<form:hidden path="codiceFilter" />
	<form:hidden path="descrizioneFilter" />
	<form:hidden path="keyDirezioneFilter" />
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
						<div class="col-xs-12 col-sm-12 col-md-11 col-lg-11">
							<div class="form-group">
								<label for="dipartimentoFunzionaleSource.codice">Dipartimento:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="dipartimentoFunzionaleSource.codice" disabled="${operation eq 'MODIFY'}" cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona un dipartimento...</form:option>
									<c:forEach items="${dipartimenti}" var="dipartimento">
										<form:option value="${dipartimento.codice}" title="${dipartimento.descrizione}">${dipartimento.descrizioneEstesa}</form:option>
									</c:forEach>
								</form:select>
								<form:hidden path="dipartimentoFunzionaleSource.codice" disabled="${operation eq 'MODIFY' ? false : true}" />
								<form:errors path="dipartimentoFunzionaleSource.codice" cssClass="text-error" />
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
								<form:input path="descrizione" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or (not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DENOMINAZIONE, attribute.azione.config.codice))}' data-descrizione="${attribute.descrizione}" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:hidden path="descrizione" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or (not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DENOMINAZIONE, attribute.azione.config.codice)) ? false : true}' />
								<form:errors path="descrizione" cssClass="text-error" />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="direzione.key">Direzione Funzionale:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="direzione.key" disabled='${attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key or (attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and attribute.flagRiepilogoPianoOrganizzativoProposto eq "N")}' cssClass="form-control" cssErrorClass="form-control input-error">
									<form:option value="">Seleziona una direzione...</form:option>
									<form:options items="${direzioni}" itemValue="key" itemLabel="descrizione" />
								</form:select>
								<form:hidden path="direzione.key" disabled='${attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key or (attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and attribute.flagRiepilogoPianoOrganizzativoProposto eq "N") ? false : true}' />
								<form:errors path="direzione.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<label for="azione.key">Azione:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="azione.key" disabled='${attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key or (attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and attribute.flagRiepilogoPianoOrganizzativoProposto eq "N")}' cssClass="form-control" cssErrorClass="form-control input-error">
									<c:forEach items="${azioni}" var="azione">
										<form:option value="${azione.key}" data-codice-config="${azione.config.codice}" disabled="${azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE}">${azione.descrizione}</form:option>
									</c:forEach>
								</form:select>
								<form:hidden path="azione.key" disabled="${attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_MANTENERE}" />
								<form:hidden path="azione.config.codice" />
								<form:errors path="azione.key" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label for="dataAttuazione">Data Attivazione:&nbsp;<strong class="text-danger">(*)</strong></label>
							<div class="input-group date">
								<form:input path="dataAttuazione" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DATA_ATTIVAZIONE, attribute.azione.config.codice) or (attribute.flagApprovazioneDataAttuazione eq "Y")}' data-data-attuazione="${attribute.dataAttuazione}" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:hidden path="dataAttuazione" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DATA_ATTIVAZIONE, attribute.azione.config.codice) or (attribute.flagApprovazioneDataAttuazione eq "Y") ? false : true}' />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataAttuazione" cssClass="text-error" />
							<div class="form-group">
								<label class="checkbox-inline checkbox-inline-flag-data-approvazione" for="flagApprovazioneDataAttuazione">
									<form:checkbox path="flagApprovazioneDataAttuazione" value="Y" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DATA_ATTIVAZIONE, attribute.azione.config.codice)}' data-flag-attivazione-dta="${attribute.flagApprovazioneDataAttuazione}" data-toggle="tooltip" title="Dalla data approvazione POAS" />
									<form:hidden path="flagApprovazioneDataAttuazione" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or not fn:contains(ConfigConstants.CONFIG_AZIONI_SU_DATA_ATTIVAZIONE, attribute.azione.config.codice) ? false : true}' />
									dalla data approvazione POAS
								</label>
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-3 col-lg-3">
							<label for="dataTermine">Data Termine:&nbsp;<strong class="text-danger">(**)</strong></label>
							<div class="input-group date">
								<form:input path="dataTermine" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or (attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) or (attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE and attribute.flagApprovazioneDataTermine eq "Y")}' autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:hidden path="dataTermine" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or (attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE) or (attribute.azione.config.codice eq ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE and attribute.flagApprovazioneDataTermine eq "Y") ? false : true}' />
								<div class="input-group-addon">
									<span class="fas fa-calendar-alt"></span>
								</div>
							</div>
							<form:errors path="dataTermine" cssClass="text-error" />
							<div class="form-group">
								<label class="checkbox-inline checkbox-inline-flag-data-approvazione" for="flagApprovazioneDataTermine">
									<form:checkbox path="flagApprovazioneDataTermine" value="Y" disabled='${(attribute.dipartimentoFunzionaleEnti[0].ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key) or (attribute.azione.config.codice ne ConfigConstants.CONFIG_CODICE_AZIONE_SOPPRIMERE)}' data-toggle="tooltip" title="Dalla data approvazione POAS" />
									dalla data approvazione POAS
								</label>
							</div>
						</div>
					</div>
					<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) or (ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC eq ConfigConstants.CONFIG_CODICE_TIPO_RUOLO_ADMIN_SISTEMA)}">
						<div class="row">
							<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
								<div class="form-group">
									<label for="nota">Note:&nbsp;</label>
									<form:textarea path="nota" disabled='${attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and attribute.dipartimentoFunzionaleEnti[0].flagCapofila ne "Y"}' cols="40" rows="2" cssClass="form-control" />
								</div>
							</div>
						</div>
					</c:if>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label for="competenza">Competenze (Funzionigramma):&nbsp;</label>
								<form:textarea path="competenza" disabled='${attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and attribute.dipartimentoFunzionaleEnti[0].flagCapofila ne "Y"}' cols="40" rows="10" cssClass="form-control summernote" />
								<form:hidden path="competenza" disabled='${attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and attribute.dipartimentoFunzionaleEnti[0].flagCapofila ne "Y" ? false : true}' />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="panel panel-default panel-with-table">
								<div class="panel-heading">
									<div class="row">
										<div class="col-xs-6 col-sm-6 col-md-6 col-lg-6">
											<strong>Enti</strong>
										</div>
										<c:if test='${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() and ((operation eq "INSERT") or (operation eq "MODIFY" and attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key))}'>
											<div class="col-xs-6 col-sm-6 col-md-6 col-lg-6 text-right">
												<a href="javascript:void(0);" data-toggle="modal" data-target="#modal_enti"><span class="fas fa-plus"></span></a>
											</div>
										</c:if>
									</div>
								</div>
								<div class="panel-body">
									<div class="table-responsive">
										<table id="table-enti" class="table table-bordered table-striped table-valign-middle">
											<thead class="header-color">
												<tr>
													<th>&nbsp;</th>
													<th>Ente</th>
													<th class="text-center" colspan="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() ? 2 : 1}">Azioni</th>
												</tr>
											</thead>
											<tbody>
												<c:forEach var="dipartimentoFunzionaleEnte" varStatus="status" items="${attribute.dipartimentoFunzionaleEnti}">
													<tr>
														<td class="text-bold w150p">
															<c:choose>
																<c:when test="${status.index eq 0}">
																	Ente Capofila:
																	<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].ente.key" />
																	<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].flagCapofila" />
																</c:when>
																<c:otherwise>
																	Ente Associato:
																	<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].ente.key" />
																	<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].flagCapofila" value="N" />
																</c:otherwise>
															</c:choose>
															<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].key" value="${dipartimentoFunzionaleEnte.key}" />
														</td>
														<td class="${not empty dipartimentoFunzionaleEnte.ente.ultimoPianoOrganizzativo.stato.config.codice and fn:contains(ConfigConstants.CONFIG_STATI_BLOCCATI, dipartimentoFunzionaleEnte.ente.ultimoPianoOrganizzativo.stato.config.codice) ? 'approved' : ''}">
															<c:out value="${dipartimentoFunzionaleEnte.ente.descrizioneEstesa}" />
														</td>
														<td class="text-center w45p">
															<c:choose>
																<c:when test="${attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key}">
																	<c:choose>
																		<c:when test="${status.index ne 0 and empty dipartimentoFunzionaleEnte.flagAccettazione}">
																			<span class="fa-solid fa-triangle-exclamation fa-orange" data-toggle="tooltip" title="Da Confermare"></span>
																		</c:when>
																		<c:when test="${status.index ne 0 and dipartimentoFunzionaleEnte.flagAccettazione eq 'Y'}">
																			<span class="fa-solid fa-circle-xmark fa-green" data-toggle="tooltip" title="Confermato"></span>
																		</c:when>
																		<c:when test="${status.index ne 0 and dipartimentoFunzionaleEnte.flagAccettazione eq 'N'}">
																			<span class="fa-solid fa-circle-xmark fa-red" data-toggle="tooltip" title="Rifiutato"></span>
																		</c:when>
																		<c:otherwise>
																			-
																		</c:otherwise>
																	</c:choose>
																	<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].flagAccettazione" />
																</c:when>
																<c:otherwise>
																	<c:choose>
																		<c:when test="${dipartimentoFunzionaleEnte.ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key}">
																			<select name="dipartimentoFunzionaleEnti[${status.index}].flagAccettazione" class="form-control input-sm" data-style="w100p">
																				<option value="" ${empty dipartimentoFunzionaleEnte.flagAccettazione ? "selected" : ""}>Da Confermare</option>
																				<option value="Y" ${dipartimentoFunzionaleEnte.flagAccettazione eq "Y" ? "selected" : ""}>Accetta</option>
																				<option value="N" ${dipartimentoFunzionaleEnte.flagAccettazione eq "N" ? "selected" : ""}>Rifiuta</option>
																			</select>
																		</c:when>
																		<c:when test="${dipartimentoFunzionaleEnte.ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and dipartimentoFunzionaleEnte.flagCapofila eq 'N' and dipartimentoFunzionaleEnte.flagAccettazione eq 'Y'}">
																			<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].flagAccettazione" />
																			<span class="fa-solid fa-circle-xmark fa-green" data-toggle="tooltip" title="Confermato"></span>
																		</c:when>
																		<c:when test="${dipartimentoFunzionaleEnte.ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and dipartimentoFunzionaleEnte.flagCapofila eq 'N' and dipartimentoFunzionaleEnte.flagAccettazione eq 'N'}">
																			<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].flagAccettazione" />
																			<span class="fa-solid fa-circle-xmark fa-red" data-toggle="tooltip" title="Rifiutato"></span>
																		</c:when>
																		<c:when test="${dipartimentoFunzionaleEnte.ente.key ne ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and dipartimentoFunzionaleEnte.flagCapofila eq 'N' and empty dipartimentoFunzionaleEnte.flagAccettazione}">
																			<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].flagAccettazione" />
																			<span class="fa-solid fa-triangle-exclamation fa-orange" data-toggle="tooltip" title="Da Confermare"></span>
																		</c:when>
																		<c:otherwise>
																			<form:hidden path="dipartimentoFunzionaleEnti[${status.index}].flagAccettazione" />
																			-
																		</c:otherwise>
																	</c:choose>
																</c:otherwise>
															</c:choose>
														</td>
														<c:if test='${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}'>
															<td class="text-center w45p">
																<c:choose>
																	<c:when test='${status.index eq 0}'>-</c:when>
																	<c:when test='${status.index ne 0 and fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ((operation eq "INSERT") or (operation eq "MODIFY" and attribute.dipartimentoFunzionaleEnti[0].ente.key eq ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.key and (not fn:contains(ConfigConstants.CONFIG_STATI_BLOCCATI, dipartimentoFunzionaleEnte.ente.ultimoPianoOrganizzativo.stato.config.codice) or empty dipartimentoFunzionaleEnte.ente.key) and dipartimentoFunzionaleEnte.flagAccettazione ne "Y"))}'>
																		<a href="javascript:void(0);" id="elimina_ente" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
																	</c:when>
																	<c:otherwise><span class="fas fa-trash fa-disabled"></span></c:otherwise>
																</c:choose>
															</td>
														</c:if>
													</tr>
												</c:forEach>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="panel panel-default panel-with-table">
								<div class="panel-heading">
									<div class="row">
										<div class="col-xs-6 col-sm-6 col-md-6 col-lg-6">
											<strong>Strutture Collegate</strong>
										</div>
										<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}">
											<div class="col-xs-6 col-sm-6 col-md-6 col-lg-6 text-right">
												<a href="javascript:void(0);" data-toggle="modal" data-target="#modal_unita_organizzative"><span class="fas fa-plus"></span></a>
											</div>
										</c:if>
									</div>
								</div>
								<div class="panel-body">
									<div class="table-responsive">
										<table id="table-unita-organizzative" class="table table-bordered table-striped">
											<thead class="header-color">
												<tr>
													<th>Dip./Dir.</th>
													<th>Codice</th>
													<th>Denominazione</th>
													<th>Presidio</th>
													<th>Tipologia</th>
													<th>Data Attivazione</th>
													<th class="text-center" colspan='${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() ? "2" : ""}'>Azioni</th>
												</tr>
											</thead>
											<tbody>
												<c:choose>
													<c:when test="${empty attribute.dipartimentoFunzionaleUnitaOrganizzative}">
														<tr><td class="text-center" colspan='${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime() ? "8" : "7"}'>Nessuna struttura presente.</td></tr>
													</c:when>
													<c:otherwise>
														<c:forEach var="dipartimentoFunzionaleUnitaOrganizzativa" varStatus="status" items="${attribute.dipartimentoFunzionaleUnitaOrganizzative}">
															<tr data-unita-organizzativa-row='${status.index}'>
																<td class="text-nowrap">
																	<span data-toggle="tooltip" title="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.dipartimentoGestionale.descrizioneEstesa}">
																		<c:out value="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.dipartimentoGestionale.codice}" />
																	</span>
																	<form:hidden path="dipartimentoFunzionaleUnitaOrganizzative[${status.index}].unitaOrganizzativa.key" value="${dipartimentoFunzionaleUnitaOrganizzative[status.index].unitaOrganizzativa.key}" />
																	<form:hidden path="dipartimentoFunzionaleUnitaOrganizzative[${status.index}].key" value="${dipartimentoFunzionaleUnitaOrganizzative[status.index].key}" />
																</td>
																<td class="text-nowrap"><c:out value="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.codice}" /></td>
																<td class="text-nowrap">
																	<span data-toggle="tooltip" title="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.descrizione}">
																		${fn:length(dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.descrizione) gt 35 ? fn:substring(dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.descrizione, 0, 35).concat('...') : dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.descrizione}
																	</span>
																</td>
																<td class="text-nowrap">
																	<span data-toggle="tooltip" title="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.presidioSource.descrizione}">
																		<c:out value="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.presidioSource.codice}" />
																	</span>
																</td>
																<td class="text-nowrap">
																	<span data-toggle="tooltip" title="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.tipologiaStruttura.descrizione}">
																		<c:out value="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.tipologiaStruttura.codice}" />
																	</span>
																</td>
																<td class="text-nowrap">
																	<c:choose>
																		<c:when test='${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.flagApprovazioneDataAttuazione eq "Y"}'>
																			<span>DATA APPROVAZIONE</span> 
																		</c:when>
																		<c:otherwise>
																			<c:out value="${dipartimentoFunzionaleUnitaOrganizzativa.unitaOrganizzativa.dataAttuazione}" />
																		</c:otherwise>
																	</c:choose>
																</td>
																<c:choose>
																	<c:when test='${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}'>
																		<td class="text-nowrap text-center w45p">
																			<a href="javascript:void(0);" id="mostra_unita_organizzativa" data-toggle="tooltip" title="Mostra Contributo"><span class="fa-regular fa-message"></span></a>
																		</td>
																		<td class="text-nowrap text-center w45p">
																			<a href="javascript:void(0);" id="elimina_unita_organizzativa" data-toggle="tooltip" title="Elimina"><span class="fas fa-trash"></span></a>
																		</td>
																	</c:when>
																	<c:otherwise>
																		<td class="text-nowrap text-center w45p">
																			<a href="javascript:void(0);" id="mostra_unita_organizzativa" data-toggle="tooltip" title="Mostra Contributo"><span class="fa-regular fa-message"></span></a>
																		</td>
																	</c:otherwise>
																</c:choose>	
															</tr>
															<tr data-unita-organizzativa-row='${status.index}' class="hidden">
																<td colspan="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE ? '8' : '7'}">
																	<form:textarea id="dipartimentoFunzionaleUnitaOrganizzative[${status.index}].competenza" path="dipartimentoFunzionaleUnitaOrganizzative[${status.index}].competenza" cols="140" rows="5" cssClass="form-control summernote" />
																</td>
															</tr>
														</c:forEach>
													</c:otherwise>
												</c:choose>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_PIANO_ORGANIZZATIVO, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC) and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.stato.config.codice eq ConfigConstants.CONFIG_CODICE_STATO_PROPOSTO and ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.ente.dataFineValidita.getTime() ge ATTRIBUTE_CURRENT_DATE and ATTRIBUTE_CURRENT_DATE ge ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataInizioProtocollazione.getTime() and ATTRIBUTE_CURRENT_DATE le ATTRIBUTE_CURRENT_PIANO_ORGANIZZATIVO.dataFineProtocollazione.getTime()}">
					<span class="pull-right">
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_DIPARTIMENTI_FUNZIONALI_INTERAZIENDALI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
					</span>
				</c:if>
			</div>
		</div>
	</div>
</form:form>