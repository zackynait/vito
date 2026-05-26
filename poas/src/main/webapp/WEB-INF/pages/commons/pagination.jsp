<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<nav id="navbar-pagination">
	<ul class="pagination pull-left" aria-label="Paginatore">
		<li>
			<c:choose>
				<c:when test="${ATTRIBUTE_CURRENT_TOTAL_RECORDS gt 1}">
					<a>Da <c:out value="${ATTRIBUTE_CURRENT_LOW_RECORD}" /> a <c:out value="${ATTRIBUTE_CURRENT_HIGH_RECORD}" /> su <c:out value="${ATTRIBUTE_CURRENT_TOTAL_RECORDS}" /> elementi.</a>
				</c:when>
				<c:when test="${ATTRIBUTE_CURRENT_TOTAL_RECORDS eq 1}">
					<a>Da <c:out value="${ATTRIBUTE_CURRENT_LOW_RECORD}" /> a <c:out value="${ATTRIBUTE_CURRENT_HIGH_RECORD}" /> su <c:out value="${ATTRIBUTE_CURRENT_TOTAL_RECORDS}" /> elemento.</a>
				</c:when>
				<c:otherwise>
					<a>Nessun elemento.</a>
				</c:otherwise>
			</c:choose>
		</li>
	</ul>

	<ul class="pagination pull-right" aria-label="Paginatore">
		<li>
			<a href="${ATTRIBUTE_CURRENT_URI_PAGE}?currentPage=1" id="linkPage" data-toggle="tooltip" title="Prima pagina">&laquo;</a>
		</li>
		<li>
			<c:choose>
				<c:when test="${ATTRIBUTE_CURRENT_PAGE eq 1}">
					<a href="${ATTRIBUTE_CURRENT_URI_PAGE}?currentPage=1" id="linkPage" data-toggle="tooltip" title="Pagina precedente">&lsaquo;</a>
				</c:when>
				<c:otherwise>
					<a href="${ATTRIBUTE_CURRENT_URI_PAGE}?currentPage=${ATTRIBUTE_CURRENT_PAGE-1}" id="linkPage" data-toggle="tooltip" title="Pagina precedente">&lsaquo;</a>
				</c:otherwise>
			</c:choose>
		</li>
		
		<c:if test="${ATTRIBUTE_CURRENT_LOW_PAGE gt 1}">
			<li><a>...</a></li>
		</c:if>
		
		<c:forEach var="numPage" begin="${ATTRIBUTE_CURRENT_LOW_PAGE}" end="${ATTRIBUTE_CURRENT_HIGH_PAGE}">
			<c:choose>
				<c:when test="${numPage eq ATTRIBUTE_CURRENT_PAGE}">
					<li class="active">
						<span data-toggle="tooltip" title="Pagina <c:out value="${numPage}" />"><c:out value="${numPage}" /></span>
					</li>
				</c:when>
				<c:otherwise>
					<li>
						<a href="${ATTRIBUTE_CURRENT_URI_PAGE}?currentPage=${numPage}" id="linkPage" data-toggle="tooltip" title="Pagina ${numPage}"><c:out value="${numPage}" /></a>
					</li>
				</c:otherwise>
			</c:choose>
		</c:forEach>
		
		<c:if test="${ATTRIBUTE_CURRENT_HIGH_PAGE lt ATTRIBUTE_CURRENT_TOTAL_PAGES}">
			<li><a>...</a></li>
		</c:if>
		
		<li>
			<c:choose>
				<c:when test="${ATTRIBUTE_CURRENT_PAGE eq ATTRIBUTE_CURRENT_TOTAL_PAGES}">
					<a href="${ATTRIBUTE_CURRENT_URI_PAGE}?currentPage=${ATTRIBUTE_CURRENT_TOTAL_PAGES}" id="linkPage" data-toggle="tooltip" title="Pagina successiva">&rsaquo;</a>
				</c:when>
				<c:otherwise>
					<a href="${ATTRIBUTE_CURRENT_URI_PAGE}?currentPage=${ATTRIBUTE_CURRENT_PAGE+1}" id="linkPage" data-toggle="tooltip" title="Pagina successiva">&rsaquo;</a>
				</c:otherwise>
			</c:choose>
		</li>
		<li>
			<a href="${ATTRIBUTE_CURRENT_URI_PAGE}?currentPage=${ATTRIBUTE_CURRENT_TOTAL_PAGES}" id="linkPage" data-toggle="tooltip" title="Ultima pagina">&raquo;</a>
		</li>
	</ul>
</nav>