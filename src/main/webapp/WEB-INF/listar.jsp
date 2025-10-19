<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilo.css" />
    <title>Lista de catalogos</title>
</head>
<body>
    <h1>Catálogo</h1>
    <a href="${pageContext.request.contextPath}/CatalogoServelet?acao=editar">Novo</a>
    <table border="1">
        <tr>
            <th>ID</th><th>Título</th><th>Autor</th><th>Ano</th><th>Gênero</th><th>Ações</th>
        </tr>
        <c:forEach var="l" items="${catalogos}">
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
</body>
</html>
