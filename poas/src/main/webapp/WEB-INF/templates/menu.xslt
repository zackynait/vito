<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet 
	version="3.0" exclude-result-prefixes="java"
	xmlns:xsl="http://www.w3.org/1999/XSL/Transform" 
	xmlns:java="http://xml.apache.org/xslt/java">
	
	<xsl:output method="html" />
	<xsl:param name="PARAMETER_XSLT_CONTEXT_PATH" />
	<xsl:param name="PARAMETER_XSLT_CODICE_MENU" />
	
	<xsl:template match="/">
		<div class="menu_verticale" role="menu">
			<div class="panel-heading panel-heading-green hidden-xs" role="menuitem" href="#filtro_target">
				<strong>MENU:</strong>
			</div>
			<ul class="list-group panel">
				<xsl:apply-templates select="//menu[descendant::livello[text()='1']]">
					<xsl:sort select="ordine" data-type="number" />
				</xsl:apply-templates>
			</ul>
		</div>
	</xsl:template>
	
	<xsl:template match="menu">
		<xsl:variable name="codice" select="codice" />
		<xsl:variable name="link" select="link" />
		
		<xsl:choose>
			<xsl:when test="count(//menu[descendant::codicePadre[text()=$codice]])>0">
				<li class="list-group-item">
					<a href="#{$codice}" data-toggle="collapse" aria-haspopup="true" aria-expanded="true">
						<xsl:value-of select="descrizione" />
						<span>
							<xsl:choose>
								<xsl:when test="starts-with($PARAMETER_XSLT_CODICE_MENU, $codice)">
									<xsl:attribute name="class"><xsl:text>fa-solid fa-chevron-up pull-right</xsl:text></xsl:attribute>
								</xsl:when>
								<xsl:otherwise>
									<xsl:attribute name="class"><xsl:text>fa-solid fa-chevron-down pull-right</xsl:text></xsl:attribute>
								</xsl:otherwise>
							</xsl:choose>
						</span>
					</a>
				</li>
				
				<ul role="menu" id="{$codice}" aria-expanded="true">
					<xsl:choose>
						<xsl:when test="starts-with($PARAMETER_XSLT_CODICE_MENU, $codice)">
							<xsl:attribute name="class"><xsl:text>list-group-submenu collapse in</xsl:text></xsl:attribute>
						</xsl:when>
						<xsl:otherwise>
							<xsl:attribute name="class"><xsl:text>list-group-submenu collapse</xsl:text></xsl:attribute>
						</xsl:otherwise>
					</xsl:choose>
					
					<xsl:apply-templates select="//menu[descendant::codicePadre[text()=$codice]]">
						<xsl:sort select="ordine" data-type="number" />
					</xsl:apply-templates>
				</ul>
			</xsl:when>
			<xsl:otherwise>
				<li class="list-group-item" role="menuitem">
					<xsl:choose>
						<xsl:when test="link[text()!='']">
							<a id="{$codice}" href="{$PARAMETER_XSLT_CONTEXT_PATH}{$link}">
								<xsl:if test="$PARAMETER_XSLT_CODICE_MENU=$codice">
									<xsl:attribute name="class"><xsl:text>active</xsl:text></xsl:attribute>
								</xsl:if>
								<xsl:value-of select="descrizione" />
							</a>
						</xsl:when>
						<xsl:otherwise>
							<a id="{$codice}" href="javascript:void(0);">
								<xsl:if test="$PARAMETER_XSLT_CODICE_MENU=$codice">
									<xsl:attribute name="class"><xsl:text>active</xsl:text></xsl:attribute>
								</xsl:if>
								<xsl:value-of select="descrizione" />
							</a>
						</xsl:otherwise>
					</xsl:choose>
				</li>
			</xsl:otherwise>
		</xsl:choose>
	</xsl:template>
</xsl:stylesheet>