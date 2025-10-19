package br.edu.faculdade.catalogo.dao;

import br.edu.faculdade.catalogo.appdbcontext.ConnectionFactory;
import br.edu.faculdade.catalogo.model.CatalogoModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CatalogoDao {

    public List<CatalogoModel> listarTodos() {
        List<CatalogoModel> lista = new ArrayList<>();
        String sql = "SELECT id, titulo, autor, ano, genero, sinopse FROM catalogo";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                CatalogoModel c = new CatalogoModel();
                c.setId(rs.getInt("id"));
                c.setTitulo(rs.getString("titulo"));
                c.setAutor(rs.getString("autor"));
                c.setAno(rs.getInt("ano"));
                c.setGenero(rs.getString("genero"));
                c.setSinopse(rs.getString("sinopse"));
                lista.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    public CatalogoModel buscarPorId(int id) {
        String sql = "SELECT id, titulo, autor, ano, genero, sinopse FROM catalogo WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    CatalogoModel c = new CatalogoModel();
                    c.setId(rs.getInt("id"));
                    c.setTitulo(rs.getString("titulo"));
                    c.setAutor(rs.getString("autor"));
                    c.setAno(rs.getInt("ano"));
                    c.setGenero(rs.getString("genero"));
                    c.setSinopse(rs.getString("sinopse"));
                    return c;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public void inserir(CatalogoModel c) {
        String sql = "INSERT INTO catalogo (titulo, autor, ano, genero, sinopse) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getTitulo());
            ps.setString(2, c.getAutor());
            ps.setInt(3, c.getAno());
            ps.setString(4, c.getGenero());
            ps.setString(5, c.getSinopse());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

   public void atualizar(CatalogoModel catalogo) {
    String sql = "UPDATE catalogo SET titulo = ?, autor = ?, ano = ?, genero = ?, sinopse = ? WHERE id = ?";

    try (Connection con = ConnectionFactory.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, catalogo.getTitulo());
        pst.setString(2, catalogo.getAutor());
        pst.setInt(3, catalogo.getAno());
        pst.setString(4, catalogo.getGenero());
        pst.setString(5, catalogo.getSinopse());
        pst.setInt(6, catalogo.getId());

        pst.executeUpdate();

    } catch (SQLException e) {
        throw new RuntimeException("Erro ao atualizar catálogo", e);
    }
}

    public void excluir(int id) {
        String sql = "DELETE FROM catalogo WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<CatalogoModel> buscarPorTituloOuAutor(String termo) {
        List<CatalogoModel> lista = new ArrayList<>();
        String sql = "SELECT id, titulo, autor, ano, genero, sinopse FROM catalogo WHERE titulo LIKE ? OR autor LIKE ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String like = "%" + termo + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CatalogoModel c = new CatalogoModel();
                    c.setId(rs.getInt("id"));
                    c.setTitulo(rs.getString("titulo"));
                    c.setAutor(rs.getString("autor"));
                    c.setAno(rs.getInt("ano"));
                    c.setGenero(rs.getString("genero"));
                    c.setSinopse(rs.getString("sinopse"));
                    lista.add(c);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
}
