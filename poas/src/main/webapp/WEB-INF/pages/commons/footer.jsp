<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<div id="footer" class="text-center">
	<span>&copy; Copyright Regione Lombardia</span><span class="hidden-xs"> - Tutti i diritti riservati (<spring:eval expression="@environment.getProperty('application.default.version.number')" />)</span>
</div>