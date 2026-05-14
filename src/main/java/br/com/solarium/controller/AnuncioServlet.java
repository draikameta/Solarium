package br.com.solarium.controller;

import br.com.solarium.dao.AnuncioDAO;
import br.com.solarium.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/publicar")
public class AnuncioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");

        if (usuario == null) {
            response.sendRedirect("index.html");
            return;
        }

        String titulo = request.getParameter("titulo");
        String descricao = request.getParameter("descricao");
        double preco = Double.parseDouble(request.getParameter("preco"));
        String imagem = request.getParameter("imagem");
        String marca = request.getParameter("marca");
        String potenciaStr = request.getParameter("potenciaWatts");
        Integer potenciaWatts = (potenciaStr != null && !potenciaStr.isEmpty()) ? Integer.parseInt(potenciaStr) : null;
        String condicao = request.getParameter("condicao");
        String tipo = request.getParameter("tipo");
        String especificacoes = request.getParameter("especificacoes");

        try {
            new AnuncioDAO().publicarAnuncio(usuario.getId(), titulo, descricao,
                    preco, imagem, marca, potenciaWatts, condicao, tipo, especificacoes);
            response.sendRedirect("shop.html");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}