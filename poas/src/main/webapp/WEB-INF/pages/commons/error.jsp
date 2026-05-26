<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="jumbotron">
	<h1 class="text-center">Attenzione</h1>
	<p class="text-center"><c:out value="${ATTRIBUTE_MESSAGE}" escapeXml="false" /></p>
</div>