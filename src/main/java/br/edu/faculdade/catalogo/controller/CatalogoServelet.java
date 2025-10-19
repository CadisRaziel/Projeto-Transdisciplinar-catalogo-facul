package br.edu.faculdade.catalogo.controller;

import br.edu.faculdade.catalogo.dao.CatalogoDao;
import br.edu.faculdade.catalogo.model.CatalogoModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/CatalogoServelet")
public class CatalogoServelet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CatalogoDao dao;

    @Override
    public void init() {
        dao = new CatalogoDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String acao = request.getParameter("acao");

        if (acao == null || acao.equals("listar")) {
            List<CatalogoModel> catalogos = dao.listarTodos();
            request.setAttribute("catalogos", catalogos);
            request.getRequestDispatcher("/WEB-INF/listar.jsp").forward(request, response);

        } else if (acao.equals("editar")) {
            String idStr = request.getParameter("id");
            CatalogoModel catalogo = null;

            if (idStr != null && !idStr.isEmpty()) {
                try {
                    int id = Integer.parseInt(idStr);
                    catalogo = dao.buscarPorId(id);  // busca registro existente
                } catch (NumberFormatException e) {
                    // caso o id seja inválido, cria um catálogo vazio
                    catalogo = new CatalogoModel();
                }
            } else {
                catalogo = new CatalogoModel(); // novo registro
            }

            request.setAttribute("catalogo", catalogo);
            request.getRequestDispatcher("/WEB-INF/formulario.jsp").forward(request, response);

        } else if (acao.equals("excluir")) {
            String idStr = request.getParameter("id");
            if (idStr != null && !idStr.isEmpty()) {
                try {
                    int id = Integer.parseInt(idStr);
                    dao.excluir(id);
                } catch (NumberFormatException e) {
                    // id inválido, não faz nada
                }
            }
            response.sendRedirect(request.getContextPath() + "/CatalogoServelet?acao=listar");

        } else if (acao.equals("buscar")) {
            String termo = request.getParameter("termo");
            List<CatalogoModel> resultadoCatalogos = dao.buscarPorTituloOuAutor(termo);
            request.setAttribute("resultados", resultadoCatalogos);
            request.getRequestDispatcher("/WEB-INF/resultadoBusca.jsp").forward(request, response);

        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Ação inválida");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idParam = request.getParameter("id");
        String titulo = request.getParameter("titulo");
        String autor = request.getParameter("autor");
        String anoParam = request.getParameter("ano");
        String genero = request.getParameter("genero");
        String sinopse = request.getParameter("sinopse");

        // validações básicas
        int ano = 0;
        try {
            if (anoParam != null && !anoParam.isEmpty()) {
                ano = Integer.parseInt(anoParam);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("erro", "Ano inválido");
            request.getRequestDispatcher("/WEB-INF/formulario.jsp").forward(request, response);
            return;
        }

        CatalogoModel catalogoModel = new CatalogoModel();
        catalogoModel.setTitulo(titulo);
        catalogoModel.setAutor(autor);
        catalogoModel.setAno(ano);
        catalogoModel.setGenero(genero);
        catalogoModel.setSinopse(sinopse);

        if (idParam == null || idParam.isEmpty()) {
            dao.inserir(catalogoModel);
        } else {
            try {
                catalogoModel.setId(Integer.parseInt(idParam));
                dao.atualizar(catalogoModel);
            } catch (NumberFormatException e) {
                // id inválido, insere como novo
                dao.inserir(catalogoModel);
            }
        }

        response.sendRedirect(request.getContextPath() + "/CatalogoServelet?acao=listar");
    }
}
