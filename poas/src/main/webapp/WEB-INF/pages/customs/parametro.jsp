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

<form:form action="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PARAMETRI}${SpringConstants.REQUEST_MAPPING_LOAD}" method="post" role="form" modelAttribute="attribute">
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
					<span class="pull-right"><strong class="text-danger">(*) campo obbligatorio</strong></span>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-xs-12 col-sm-12 col-md-8 col-lg-8">
							<div class="form-group">
								<label for="descrizione">Descrizione:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="descrizione" disabled="true" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:hidden path="descrizione" />
								<form:errors path="descrizione" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2">
							<div class="form-group">
								<label for="valore">Valore:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:input path="valore" autocomplete="off" cssClass="form-control" cssErrorClass="form-control input-error" />
								<form:errors path="valore" cssClass="text-error" />
							</div>
						</div>
						<div class="col-xs-12 col-sm-12 col-md-2 col-lg-2">
							<div class="form-group">
								<label for="tipo">Tipo:&nbsp;<strong class="text-danger">(*)</strong></label>
								<form:select path="tipo" disabled="true" cssClass="form-control">
									<form:option value="">-</form:option>
									<form:option value="DATE">DATA</form:option>
									<form:option value="INTEGER">INTERO</form:option>
									<form:option value="VARCHAR">STRINGA</form:option>
								</form:select>
								<form:hidden path="tipo" />
								<form:errors path="tipo" cssClass="text-error" />
							</div>
						</div>
					</div>
				</div>
			</div>
			
			<div id="well-buttons" class="well well-transparent well-sm">
				<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PARAMETRI}${SpringConstants.REQUEST_MAPPING_PAGING_LOAD}" id="indietro" class="btn btn-default btn-lg" role="button">Indietro</a>
				<span class="pull-right">
					<a href="${pageContext.request.contextPath}${SpringConstants.REQUEST_MAPPING_PARAMETRI}${SpringConstants.REQUEST_MAPPING_MANAGE}" id="salva" class="btn btn-primary btn-lg" role="button">Salva</a>
				</span>
			</div>
		</div>
	</div>
</form:form>