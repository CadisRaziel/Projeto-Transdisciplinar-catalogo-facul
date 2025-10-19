<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/><title>Formulário</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilo.css" />
</head>
<body>
    <h1>Formulário</h1>
    <form class="form-centralizado" action="${pageContext.request.contextPath}/CatalogoServelet" method="post">
        <input type="hidden" name="id" value="${catalogo.id}" />
        Título: <input type="text" name="titulo" value="${catalogo.titulo}" /><br/>
        Autor: <input type="text" name="autor" value="${catalogo.autor}" /><br/>
        Ano: <input type="number" name="ano" value="${catalogo.ano}" /><br/>
        Gênero: <input type="text" name="genero" value="${catalogo.genero}" /><br/>
        Sinopse: <textarea name="sinopse">${catalogo.sinopse}</textarea><br/>
        <button type="submit">Salvar</button>
    </form>
    <a href="${pageContext.request.contextPath}/CatalogoServelet?acao=listar">Voltar</a>
</body>
</html>
