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

<form:form id="nextForm" action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI_NUOVI}${SpringConstants.REQUEST_MAPPING_STEP}/${step+1}" method="post" role="form" modelAttribute="attribute">
	<div class="row">
		<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
			<div class="panel panel-default">
				<div class="panel-heading">
					<strong>Nuovo Piano di Organizzazione - Step <c:out value="${step}" /> - Seleziona l&apos;Operazione</strong>
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
							<div class="list-group">
								<li class="list-group-item">
									<form:radiobutton path="scelta" value="1" cssErrorClass="input-error" />
									&nbsp;&nbsp;Crea prima versione su nuovo periodo
								</li>
								<li class="list-group-item">
									<form:radiobutton path="scelta" value="2" cssErrorClass="input-error" />
									&nbsp;&nbsp;Crea nuova versione su periodo esistente
								</li>
							</div>
							<form:errors path="scelta" cssClass="text-error" />
						</div>
					</div>
				</div>
			</div>
			<div class="row">
				<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
					<div class="panel panel-default">
						<div class="panel-heading">
							<strong>Opzioni Aggiuntive</strong>
						</div>
						<div class="panel-body">
							<div class="row">
								<div class="col-xs-12 col-sm-12 col-md-12 col-lg-12">
									<div class="checkbox">
										<label>
											<form:checkbox path="flagPoasSemplificato" />
											&nbsp;&nbsp;Abilita POAS Semplificato
										</label>
									</div>
									<form:errors path="flagPoasSemplificato" cssClass="text-error" />
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PIANI_ORGANIZZATIVI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<form:button name="prosegui" class="btn btn-primary btn-lg">Prosegui</form:button>
				</span>
			</div>
		</div>
	</div>
</form:form>