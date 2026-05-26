<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<div class="jumbotron">
	<h1 class="text-center">Sessione di lavoro terminata</h1>
	<h5 class="text-center">
		<i>...redirezione automatica sul Portale di Governo Regionale...</i>
		<a id="returnUrl" href="<spring:eval expression="@environment.getProperty('application.default.url.return.page')" />" class="hidden"></a>
	</h5>
</div>