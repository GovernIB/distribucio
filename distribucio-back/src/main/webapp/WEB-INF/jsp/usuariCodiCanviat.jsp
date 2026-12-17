<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%-- Pàgina per a l'usuari que entra amb un codi que s'ha canviat (UsuariCanviCodiFilter.URL_CODI_CANVIAT). Pàgina
     pública i sense decorar. El codi nou (codiNou) el desa a la sessió el filtre; si no hi és, no es mostra. --%>
<!DOCTYPE html>
<html lang="${pageContext.response.locale.language}">
<head>
	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1.0"/>
	<title><spring:message code="usuari.codi.canviat.pagina.titol"/></title>
	<link rel="icon" type="image/svg+xml" href="<c:url value="/img/favicon.svg"/>"/>
	<link rel="icon" type="image/png" href="<c:url value="/img/favicon.png"/>"/>
	<link href="<c:url value="/webjars/bootstrap/3.3.6/dist/css/bootstrap.min.css"/>" rel="stylesheet"/>
	<link href="<c:url value="/webjars/font-awesome/4.7.0/css/font-awesome.min.css"/>" rel="stylesheet"/>
</head>
<body>
	<main class="container" style="margin-top: 80px; max-width: 640px;">
		<div class="alert alert-warning" role="alert">
			<h1 class="h4"><span class="fa fa-user" aria-hidden="true"></span> <spring:message code="usuari.codi.canviat.pagina.titol"/></h1>
			<p>
				<c:choose>
					<c:when test="${not empty codiNou}">
						<spring:message code="usuari.codi.canviat.pagina.missatge" htmlEscape="true">
							<spring:argument value="${codiNou}"/>
						</spring:message>
					</c:when>
					<c:otherwise>
						<spring:message code="usuari.codi.canviat.pagina.missatge.sense.codi"/>
					</c:otherwise>
				</c:choose>
			</p>
		</div>
		<%-- La sessió de Keycloak és del codi antic: cal tancar-la per poder entrar amb el codi nou --%>
		<a class="btn btn-primary" href="<c:url value="${logoutUrl}"/>">
			<span class="fa fa-sign-out" aria-hidden="true"></span> <spring:message code="usuari.codi.canviat.pagina.sortir"/>
		</a>
	</main>
</body>
</html>
