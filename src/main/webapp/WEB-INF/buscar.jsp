<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/><title>Buscar</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/estilo.css" />
</head>
<body>
    <h1>Buscar no Catálogo</h1>
    <form action="${pageContext.request.contextPath}/CatalogoServelet" method="get">
        <input type="hidden" name="acao" value="buscar" />
        <label for="termo">Título ou autor:</label>
        <input id="termo" name="termo" type="text" />
        <button type="submit">Pesquisar</button>
    </form>
    <p><a href="${pageContext.request.contextPath}/CatalogoServelet?acao=listar">Voltar à lista</a></p>
</body>
</html>
