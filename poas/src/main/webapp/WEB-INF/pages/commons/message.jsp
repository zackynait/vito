<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:choose>
	<c:when test="${not empty ATTRIBUTE_MESSAGE_TYPE}">
		<c:if test="${ATTRIBUTE_MESSAGE_TYPE eq 'SUCCESS'}">
			<div id="alert-message" class="alert alert-info alert-dismissible">
				<a href="#" class="close" data-dismiss="alert">&times;</a>
				<strong><c:out value="${ATTRIBUTE_MESSAGE}" escapeXml="false" /></strong>
			</div>
		</c:if>
		
		<c:if test="${ATTRIBUTE_MESSAGE_TYPE eq 'WARNING'}">
			<div id="alert-warning" class="alert alert-warning alert-dismissible">
				<a href="#" class="close" data-dismiss="alert">&times;</a>
				<strong><c:out value="${ATTRIBUTE_MESSAGE}" escapeXml="false" /></strong>
			</div>
		</c:if>
		
		<c:if test="${ATTRIBUTE_MESSAGE_TYPE eq 'ERROR'}">
			<div id="alert-error" class="alert alert-danger alert-dismissible">
				<a href="#" class="close" data-dismiss="alert">&times;</a>
				<strong><c:out value="${ATTRIBUTE_MESSAGE}" escapeXml="false" /></strong>
			</div>
		</c:if>
	</c:when>
	<c:otherwise>
		<c:if test="${not empty ATTRIBUTE_GLOBAL_ERROR}">
			<div id="alert-error" class="alert alert-danger alert-dismissible">
				<a href="#" class="close" data-dismiss="alert">&times;</a>
				<strong><c:out value="${ATTRIBUTE_GLOBAL_ERROR}" escapeXml="false" /></strong>
			</div>
		</c:if>
	</c:otherwise>
</c:choose>