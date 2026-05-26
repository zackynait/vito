<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<span class="h2"><c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" /></span>
	</div>
</div>

<hr/>

<div class="row">
	<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
		<div class="panel-group" id="accordion-msg-welcome" role="tablist">
			<div class="panel panel-default">
				<a data-toggle="collapse" data-parent="#accordion-msg-welcome" href="#msg-welcome" class="collapsed" aria-expanded="false">
					<div class="panel-heading" role="tab">
						<div class="row">
							<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
								Benvenuto in <strong>POAS</strong> - Piano di Organizzazione Aziendale Strategico
							</div>
						</div>
					</div>
				</a>
				<div id="msg-welcome" class="panel-collapse collapse in" role="tabpanel" aria-expanded="false">
					<div class="panel-body">
						<div class="jumbotron jumbotron-welcome">
							Il POAS &egrave; lo strumento programmatorio attraverso il quale l&apos;azienda, 
							nell&apos;ambito dell&apos;autonomia organizzativa e gestionale di cui dispone, 
							definisce il proprio assetto organizzativo e le relative modalit&agrave; di funzionamento, 
							al fine di realizzare gli obiettivi strategici stabiliti da Regione, nel rispetto della normativa vigente.
						</div>
					</div>
				</div>
			</div>
		</div>
		<div class="panel-group" id="accordionAvvisi" role="tablist" aria-multiselectable="true">
			<c:choose>
				<c:when test="${not empty avvisi}">
					<c:forEach var="avviso" varStatus="status" items="${avvisi}">
						<div class="panel panel-avvisi">
							<div class="panel-heading" role="tab" id="headingAvviso<c:out value='${status.index}' />">
								<div href="#avviso<c:out value='${status.index}' />" class="${status.index != 0 ? 'collapsed' : ''}" data-toggle="collapse" data-parent="#accordionAvvisi" aria-expanded="true" aria-controls="avviso<c:out value='${status.index}' />">
									<a href="javascript:void(0);"><strong>Avviso del <fmt:formatDate value="${avviso.dataInserimento}" pattern="dd/MM/yyyy HH:mm" /></strong></a>
								</div>
							</div>
							<div id="avviso<c:out value='${status.index}' />" class="panel-collapse collapse ${status.index == 0 ? 'in' : ''}" role="tabpanel" aria-labelledby="headingAvviso<c:out value='${status.index}' />">
								<div class="panel-body">
									<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_AVVISI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
										<input type="hidden" name="operation" value="" />
										<form:hidden path="key" value="${avviso.key}" />
										
										<div class="row">
											<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
												<div class="form-group">
													<textarea name="messaggio" cols="40" rows="10" class="form-control summernote"><c:out value="${avviso.messaggio}" /></textarea>
												</div>
											</div>
											<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_AVVISI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
												<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
													<span class="pull-right">
														<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_AVVISI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary" role="button">Salva</a>
														&nbsp;&nbsp;<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_AVVISI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="elimina" class="btn btn-primary" role="button">Elimina</a>
													</span>
												</div>
											</c:if>
										</div>
									</form:form>
								</div>
							</div>
						</div>
					</c:forEach>
				</c:when>
				<c:otherwise>
					<div class="jumbotron">
						<h3 class="text-center">Nessun avviso disponibile.</h3>
					</div>
				</c:otherwise>
			</c:choose>
		</div>
		
		<div id="well-buttons" class="well well-transparent well-sm">
			<c:if test="${fn:contains(ConfigConstants.CONFIG_RUOLI_AVVISI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
				<span class="pull-right">
					<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_AVVISI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
						<input type="hidden" name="operation" value="" />
						<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_AVVISI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="aggiungi" class="btn btn-default btn-lg" role="button">Aggiungi</a>
					</form:form>
				</span>
			</c:if>
		</div>
	</div>
</div>