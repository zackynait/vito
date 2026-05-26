<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<c:set var="flagEnteDisabled"><tiles:getAsString name="flag-ente-disabled" ignore="true" /></c:set>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<span class="h2">${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}</span>
	</div>
</div>

<hr/>

<form:form action="${ATTRIBUTE_CURRENT_URI_PAGE}" method="post" role="form">
	<div class="row">
		<c:if test="${not fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
			<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
				<div class="form-group">
					<select name="keyEnteGlobale" ${flagEnteDisabled eq 'Y' ? "disabled" : ""} class="form-control">
						<option value="" ${empty ATTRIBUTE_CURRENT_ENTE.key ? "selected" : ""}>Seleziona un ente...</option>
						<c:forEach items="${ATTRIBUTE_GLOBAL_ENTI}" var="ente">
							<option value="${ente.key}" ${ente.key eq ATTRIBUTE_CURRENT_ENTE.key ? "selected" : ""}>${ente.descrizioneEstesa}</option>
						</c:forEach>
					</select>
				</div>
			</div>
		</c:if>
	</div>
</form:form>

<c:if test="${empty ATTRIBUTE_CURRENT_ENTE}">
	<div class="jumbotron">
		<h3 class="text-center">Nessun ente selezionato.</h3>
	</div>
</c:if>