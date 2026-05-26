<%@ page import="it.ariaspa.poas.app.generals.constants.*" %>

<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<form:form action="${pageContext.request.contextPath}/logout" method="post" cssClass="form-inline clearfix" modelAttribute="logout" />

<div id="barra_istituzionale" class="clearfix">
	<div class="logo hidden-xs">
		<img src="<spring:url value="/static/images/logo_regione.png" />" alt="Regione Lombardia" />
	</div>
	<div class="text-center">
		<div class="area_titolo">
			<div class="sigla hidden-xs">POAS</div>
			<span class="separatore_titolo hidden-xs"> | </span> 
			<div class="titolo_esteso">Piano di Organizzazione Aziendale Strategico</div>
		</div>
	</div>
</div>

<div class="barra_voci_cerca hidden-xs">
	<ul class="voci_navigazione" role="navigation">
		<c:if test="${not empty ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC and fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
			<li><a href="${pageContext.request.contextPath}/download/manuali/Manuali_Amministratore_Ente.zip">Manuali</a></li>
		</c:if>
		<c:if test="${not empty ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC and fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
			<li><a href="${pageContext.request.contextPath}/download/manuali/Manuali_Amministratore_Regione.zip">Manuali</a></li>
		</c:if>
	</ul>
</div>

<nav id="menu-navbar" class="navbar navbar-utente navbar-fixed-top visible-xs">
	<div class="navbar-header">
		<security:authorize access="isAuthenticated()">
			<button type="button" class="navbar-toggle" data-toggle="collapse" data-target="#nav-menu" aria-expanded="false" aria-controls="navbar">
				<span class="sr-only">Apri/chiudi menu navigazione</span>
				<span class="icon-bar"></span>
				<span class="icon-bar"></span>
				<span class="icon-bar"></span>
			</button>
		</security:authorize>
		<a class="navbar-brand" href="#"><img src="<spring:url value="/static/images/logo_regione_small.png" />" alt="Regione Lombardia" /></a>
	</div>
	<div class="collapse navbar-collapse" id="nav-menu" role="menu">
		<ul class="nav navbar-nav navbar-right">
			<c:if test="${not empty ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC and fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
				<li><a href="${pageContext.request.contextPath}/download/manuali/Manuali_Amministratore_Ente.zip"><span class="fa-solid fa-book" role="presentation"></span> Manuali</a></li>
			</c:if>
			<c:if test="${not empty ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC and fn:contains(ConfigConstants.CONFIG_RUOLI_AMMINISTRATIVI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
				<li><a href="${pageContext.request.contextPath}/download/manuali/Manuali_Amministratore_Regione.zip"><span class="fa-solid fa-book" role="presentation"></span> Manuali</a></li>
			</c:if>
			<c:forEach var="menu" items="${ATTRIBUTE_MENU_HORIZONTAL}">
				<li><a href="${pageContext.request.contextPath}${menu.link}" role="menuitem"><span class="${menu.icona}" role="presentation"></span> ${menu.descrizione}</a></li>
			</c:forEach>
			<li><a id="logout" href="javascript:void(0);" role="menuitem"><span class="fa-solid fa-right-to-bracket" role="presentation"></span> Esci</a></li>
		</ul>
	</div>
</nav>

<div class="area_utente">
	<div class="container-fluid">
		<security:authorize access="isAuthenticated()">
			<security:authentication var="principal" property="principal" />
			
			<span class="nome_utente">
				<span class="fa-solid fa-user" role="presentation"></span>
				<c:out value="${principal.username}" />
				<span class="hidden-xs">
					<c:choose>
						<c:when test="${not empty ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC and fn:contains(ConfigConstants.CONFIG_RUOLI_UTENTI, ATTRIBUTE_CODICE_TIPOLOGIA_RUOLO_TRSC)}">
							<c:forEach var="utenteRuolo" items="${principal.utenteRuoli}">
								<c:if test="${utenteRuolo.flagAttivo}">
									(<c:out value="${utenteRuolo.ruolo.descrizione}" />, <c:out value="${utenteRuolo.ruolo.enteAttivo.descrizioneEstesa}" />)
								</c:if>
							</c:forEach>						
						</c:when>
						<c:otherwise>
							<c:forEach var="utenteRuolo" items="${principal.utenteRuoli}">
								<c:if test="${utenteRuolo.flagAttivo}">
									(<c:out value="${utenteRuolo.ruolo.descrizione}" />)
								</c:if>
							</c:forEach>
						</c:otherwise>
					</c:choose>
				</span>
			</span>
			
			<nav class="tools_utente hidden-xs pull-right" role="menu">
				<c:forEach var="menu" items="${ATTRIBUTE_MENU_HORIZONTAL}">
					<span class="${menu.icona}" role="presentation"></span>
					<a href="${pageContext.request.contextPath}${menu.link}" role="menuitem">${menu.descrizione}</a>
				</c:forEach>
			
				<span class="fa-solid fa-right-to-bracket" role="presentation"></span>
				<a id="logout" href="javascript:void(0);" role="menuitem">Esci</a>
			</nav>
		</security:authorize>
	</div>
</div>