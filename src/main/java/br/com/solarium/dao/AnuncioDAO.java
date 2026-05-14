package br.com.solarium.dao;

import br.com.solarium.model.Anuncio;
import br.com.solarium.util.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;
import br.com.solarium.util.ConexaoBD;
import java.util.ArrayList;
import java.util.List;

public class AnuncioDAO {
	
	public List<Anuncio> exibirAnuncios() throws SQLException {
	    String sql = "SELECT id_anuncio, id_usuario, titulo, preco, imagem, tipo FROM anuncios";
	    List<Anuncio> anuncios = new ArrayList<>();

	    try (Connection conn = ConexaoBD.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        try (ResultSet rs = stmt.executeQuery()) {
	            while (rs.next()) {
	                int idAnuncio = rs.getInt(1);
	                int idUsuario = rs.getInt(2);
	                String titulo = rs.getString(3);
	                double preco = rs.getDouble(4);
	                String imagem = rs.getString(5);
	                String tipo = rs.getString(6);

	                Anuncio anuncio = new Anuncio(idAnuncio, idUsuario, titulo, preco, imagem, tipo);
	                anuncios.add(anuncio);
	            }
	        }
	    }
	    return anuncios;
	}
	
	public List<Anuncio> exibirMeusAnuncios(int idUsuario) throws SQLException {
	    String sql = "SELECT id_anuncio, id_usuario, titulo, preco, imagem, tipo FROM anuncios WHERE id_usuario = ?";
	    List<Anuncio> anuncios = new ArrayList<>();

	    try (Connection conn = ConexaoBD.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setInt(1, idUsuario);

	        try (ResultSet rs = stmt.executeQuery()) {
	            while (rs.next()) {
	                int idAnuncio = rs.getInt(1);
	                int idUsuarioRS = rs.getInt(2);
	                String titulo = rs.getString(3);
	                double preco = rs.getDouble(4);
	                String imagem = rs.getString(5);
	                String tipo = rs.getString(6);

	                Anuncio anuncio = new Anuncio(idAnuncio, idUsuarioRS, titulo, preco, imagem, tipo);
	                anuncios.add(anuncio);
	            }
	        }
	    }
	    return anuncios;
	}
	
	public void removerAnuncio(int idAnuncio) throws SQLException {
	    String sql = "DELETE FROM anuncios WHERE id_anuncio = ?";

	    try (Connection conn = ConexaoBD.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setInt(1, idAnuncio);
	        stmt.execute();
	    }
	}

	public void publicarAnuncio(int idUsuario, String titulo, String descricao, 
	        double preco, String imagem, String marca, Integer potenciaWatts, 
	        String condicao, String tipo, String especificacoes) throws SQLException {
	        
	    String sql = "INSERT INTO anuncios (id_usuario, titulo, descricao, preco, imagem, marca, potencia_watts, condicao, tipo, especificacoes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	    try (Connection conn = ConexaoBD.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setInt(1, idUsuario);
	        stmt.setString(2, titulo);
	        stmt.setString(3, descricao);
	        stmt.setDouble(4, preco);
	        stmt.setString(5, imagem);
	        stmt.setString(6, marca);
	        stmt.setObject(7, potenciaWatts);
	        stmt.setString(8, condicao);
	        stmt.setString(9, tipo);
	        stmt.setString(10, especificacoes);

	        stmt.execute();
	    }
	}
}
