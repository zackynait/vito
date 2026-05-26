<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="jumbotron">
	<c:choose>
		<c:when test="${not empty ATTRIBUTE_SUBMESSAGE}">
			<h1 class="text-center">Attenzione</h1>
			<p class="text-center"><c:out value="${ATTRIBUTE_SUBMESSAGE}" escapeXml="false" /></p>
		</c:when>
		<c:otherwise>
			<h1 class="text-center"><c:out value="${ATTRIBUTE_MESSAGE}" escapeXml="false" /></h1>
		</c:otherwise>
	</c:choose>
	
	<p class="text-center">
		<security:authorize access="isAuthenticated()">
			<a href="${pageContext.request.contextPath}/welcome" class="btn btn-primary" role="button">Torna alla Home</a>
		</security:authorize>
		<security:authorize access="!isAuthenticated()">
			<a href='<spring:eval expression="@environment.getProperty('application.default.url.return.page')" />' class="btn btn-primary" role="button">Torna sul Portale di Governo Regionale</a>
		</security:authorize>
	</p>
</div>