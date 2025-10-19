<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/><title>Resultados da busca</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilo.css" />

</head>
<body>
    <h1>Resultados da busca</h1>

    <p><a href="${pageContext.request.contextPath}/CatalogoServelet?acao=listar">Ver todos</a></p>

    <c:choose>
        <c:when test="${empty resultados}">
            <p>Nenhum resultado encontrado para sua busca.</p>
        </c:when>
        <c:otherwise>
            <table border="1">
                <tr>
                    <th>ID</th><th>Título</th><th>Autor</th><th>Ano</th><th>Gênero</th><th>Ações</th>
                </tr>
                <c:forEach var="l" items="${resultados}">
                    <tr>
                        <td>${l.id}</td>
                        <td>${l.titulo}</td>
                        <td>${l.autor}</td>
                        <td>${l.ano}</td>
                        <td>${l.genero}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/CatalogoServelet?acao=editar&id=${l.id}">Editar</a>
                            |
                            <a href="${pageContext.request.contextPath}/CatalogoServelet?acao=excluir&id=${l.id}" onclick="return confirm('Excluir?')">Excluir</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</body>
</html>
