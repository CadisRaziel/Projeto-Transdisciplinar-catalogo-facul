<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Catálogo - Início</title>
</head>
<body>
    <h1>Bem-vindo ao Catálogo</h1>

    <!-- Barra de busca rápida -->
    <form action="${pageContext.request.contextPath}/CatalogoServelet" method="get">
        <input type="hidden" name="acao" value="buscar" />
        <input type="text" name="termo" placeholder="Pesquisar por título ou autor" />
        <button type="submit">Buscar</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/CatalogoServelet?acao=listar">Ver todos os catalogos</a>
        |
        <a href="${pageContext.request.contextPath}/CatalogoServelet?acao=editar">Adicionar catalogo</a>
    </p>

    <!-- Opcional: mostrar alguns destaques (se o servlet passar um atributo 'destaques') -->
    <c:if test="${not empty destaques}">
        <h2>Destaques</h2>
        <ul>
            <c:forEach var="d" items="${destaques}">
                <li>${d.titulo} — ${d.autor} (${d.ano})</li>
            </c:forEach>
        </ul>
    </c:if>
</body>
</html>
