<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="tiles" uri="http://tiles.apache.org/tags-tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="cssBootstrap"><tiles:getAsString name="css-bootstrap" ignore="true" /></c:set>
<c:set var="cssBootstrapDatepicker3"><tiles:getAsString name="css-bootstrap-datepicker3" ignore="true" /></c:set>
<c:set var="cssBootstrapSelect"><tiles:getAsString name="css-bootstrap-select" ignore="true" /></c:set>
<c:set var="cssBootstrapTable"><tiles:getAsString name="css-bootstrap-table" ignore="true" /></c:set>
<c:set var="cssBootstrapTableFilterControl"><tiles:getAsString name="css-bootstrap-table-filter-control" ignore="true" /></c:set>
<c:set var="cssFontAwesome"><tiles:getAsString name="css-font-awesome" ignore="true" /></c:set>
<c:set var="cssSummernote"><tiles:getAsString name="css-summernote" ignore="true" /></c:set>
<c:set var="cssRegioneLombardia"><tiles:getAsString name="css-lomb" ignore="true" /></c:set>
<c:set var="cssPortal"><tiles:getAsString name="css-portal" ignore="true" /></c:set>

<c:set var="jsJquery"><tiles:getAsString name="js-jquery" ignore="true" /></c:set>
<c:set var="jsBootstrap"><tiles:getAsString name="js-bootstrap" ignore="true" /></c:set>
<c:set var="jsBootstrapDatepicker"><tiles:getAsString name="js-bootstrap-datepicker" ignore="true" /></c:set>
<c:set var="jsBootstrapDatepickerIT"><tiles:getAsString name="js-bootstrap-datepicker-it" ignore="true" /></c:set>
<c:set var="jsBootstrapSelect"><tiles:getAsString name="js-bootstrap-select" ignore="true" /></c:set>
<c:set var="jsBootstrapSelectIT"><tiles:getAsString name="js-bootstrap-select-it" ignore="true" /></c:set>
<c:set var="jsBootstrapFilestyle"><tiles:getAsString name="js-bootstrap-filestyle" ignore="true" /></c:set>
<c:set var="jsBootstrapTable"><tiles:getAsString name="js-bootstrap-table" ignore="true" /></c:set>
<c:set var="jsBootstrapTableIT"><tiles:getAsString name="js-bootstrap-table-it" ignore="true" /></c:set>
<c:set var="jsBootstrapTableFilterControl"><tiles:getAsString name="js-bootstrap-table-filter-control" ignore="true" /></c:set>
<c:set var="jsSummernote"><tiles:getAsString name="js-summernote" ignore="true" /></c:set>
<c:set var="jsSummernoteIT"><tiles:getAsString name="js-summernote-it" ignore="true" /></c:set>
<c:set var="jsPortal"><tiles:getAsString name="js-portal" ignore="true" /></c:set>
<c:set var="jsCustom"><tiles:getAsString name="js-custom" ignore="true" /></c:set>

<c:set var="subtitle"><tiles:getAsString name="subtitle" ignore="true" /></c:set>

<!DOCTYPE html>
<html lang="it">
	<head>
		<meta charset="iso-8859-1">
		<meta http-equiv="X-UA-Compatible" content="IE=edge">
		<meta name="viewport" content="width=device-width, initial-scale=1">
		<security:csrfMetaTags />
		
		<title>
			<tiles:getAsString name="title" ignore="true" />
			<c:choose>
				<c:when test="${not empty subtitle}">
					<tiles:getAsString name="subtitle" ignore="true" />
				</c:when>
				<c:otherwise>
					- <c:out value="${sessionScope.ATTRIBUTE_SESSION_MENU.descrizione}" />
				</c:otherwise>
			</c:choose>
		</title>
		
		<link rel="shortcut icon" href="/POAS/static/images/favicon.ico" />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssBootstrap}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssBootstrapDatepicker3}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssBootstrapSelect}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssBootstrapTable}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssBootstrapTableFilterControl}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssFontAwesome}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssSummernote}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssRegioneLombardia}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />
		<link rel="stylesheet" type="text/css" href='<spring:url value="${cssPortal}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' />

		<script type="text/javascript" src='<spring:url value="${jsJquery}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrap}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrapDatepicker}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrapDatepickerIT}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrapSelect}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrapSelectIT}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrapFilestyle}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrapTable}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrapTableIT}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsBootstrapTableFilterControl}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsSummernote}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsSummernoteIT}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />' charset="utf-8"></script>
		<script type="text/javascript" src='<spring:url value="${jsPortal}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript" src='<spring:url value="${jsCustom}" />?dt=<c:out value="${ATTRIBUTE_CURRENT_DATE}" />'></script>
		<script type="text/javascript">var contextPath = "${pageContext.request.contextPath}";</script>
		
		<!-- HTML5 shim and Respond.js IE8 support of HTML5 elements and media queries -->
		<!--[if lt IE 9]>
		<script src="https://oss.maxcdn.com/libs/html5shiv/3.7.0/html5shiv.js"></script>
		<script src="https://oss.maxcdn.com/libs/respond.js/1.4.2/respond.min.js"></script>
		<![endif]-->
	</head>
	<body>
		<tiles:insertAttribute name="header" />
		
		<div class="container-fluid">
			<div class="row" id="content_row">
				<div class="col-xs-12 col-sm-4 col-md-3" id="content-menu">
					<tiles:insertAttribute name="menu" />
				</div>
				<div class="col-xs-12 col-sm-8 col-md-9" id="content">
					<tiles:insertAttribute name="message" />
					<tiles:insertAttribute name="body" />
				</div>
			</div>
		</div>
		
		<tiles:insertAttribute name="footer" />
	</body>
</html>