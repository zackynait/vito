<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="col-sx">
	<nav class="navbar navbar-default" id="navbar-menu">
		<div class="navbar-header">
			<button type="button" class="navbar-toggle" data-toggle="collapse" data-target="#menu" aria-haspopup="true">
				<span class="sr-only">Apri/chiudi menu navigazione</span>
				<span class="icon-bar"></span>
				<span class="icon-bar"></span>
				<span class="icon-bar"></span>
			</button>
			<span class="navbar-brand visible-xs">MENU</span>
		</div>
		<div class="collapse navbar-collapse" id="menu" role="menu">
			<c:out value="${ATTRIBUTE_MENU_VERTICAL}" escapeXml="false" />
		</div>
	</nav>
</div>