package br.com.estoque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import br.com.estoque.model.ConnectionFactory;
import br.com.estoque.model.Toner;

public class TonerDao {

    public void save(Toner toner) {
        
        String sql = "INSERT INTO tb_toner (nome, setor_impressora, quantidade, media_estoque) VALUES (?, ?, ?, ?)"; 
        
        Connection conn = null;
        PreparedStatement pstm = null;
        
        try {
            conn = ConnectionFactory.getConnection();
            
            pstm = conn.prepareStatement(sql);
            
            pstm.setString(1, toner.getNomeToner());
            pstm.setString(2, toner.getSetorImpressora());
            pstm.setInt(3, toner.getQuantidade());
            pstm.setInt(4, toner.getMediaEstoque());
            
            pstm.execute();
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) pstm.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
public List<Toner> listarTodos() {
        
        String sql = "SELECT * FROM tb_toner";
        
        List<Toner> toners = new ArrayList<Toner>(); // A nossa "sacola" vazia
        
        Connection conn = null;
        PreparedStatement pstm = null;
        // ResultSet é a classe que representa a "tabela" que volta do banco
        ResultSet rs = null; 
        
        try {
            conn = ConnectionFactory.getConnection();
            pstm = conn.prepareStatement(sql);
            
            rs = pstm.executeQuery(); // Agora usamos executeQuery (para buscar dados)
            
            // Enquanto tiver uma próxima linha na tabela (rs.next)...
            while (rs.next()) {
                
                Toner toner = new Toner();
                
                // Pegamos o dado da coluna e colocamos no objeto
                toner.setId(rs.getInt("id"));
                toner.setNomeToner(rs.getString("nome"));
                toner.setSetorImpressora(rs.getString("setor_impressora"));
                toner.setQuantidade(rs.getInt("quantidade"));
                toner.setMediaEstoque(rs.getInt("media_estoque"));
                
                // Adiciona o objeto preenchido na lista
                toners.add(toner);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstm != null) pstm.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        return toners; // Devolve a lista cheia para quem pediu
    }


//Método específico para o robô de e-mails
public List<Toner> listarEstoqueBaixo() {
    
    // O segredo está no WHERE
    String sql = "SELECT * FROM tb_toner WHERE quantidade < media_estoque";
    
    List<Toner> listaAlerta = new ArrayList<Toner>();
    
    Connection conn = null;
    PreparedStatement pstm = null;
    ResultSet rs = null;
    
    try {
        conn = ConnectionFactory.getConnection();
        pstm = conn.prepareStatement(sql);
        rs = pstm.executeQuery();
        
        while (rs.next()) {
            Toner toner = new Toner();
            toner.setId(rs.getInt("id"));
            toner.setNomeToner(rs.getString("nome"));
            toner.setSetorImpressora(rs.getString("setor_impressora"));
            toner.setQuantidade(rs.getInt("quantidade"));
            toner.setMediaEstoque(rs.getInt("media_estoque"));
            
            listaAlerta.add(toner);
        }
        
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try {
            if (rs != null) rs.close();
            if (pstm != null) pstm.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    return listaAlerta;
}

public void delete(int id) {
    String sql = "DELETE FROM tb_toner WHERE id = ?";

    Connection conn = null;
    PreparedStatement pstm = null;

    try {
        conn = ConnectionFactory.getConnection();
        pstm = conn.prepareStatement(sql);
        
        // Substitui a interrogação pelo ID recebido
        pstm.setInt(1, id);
        
        pstm.execute();

    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try {
            if (pstm != null) pstm.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public void adicionarEstoque(int id, int quantidadeChegada) {
	
    // O pulo do gato: o próprio SQL soma o valor atual + o novo valor
    String sql = "UPDATE tb_toner SET quantidade = quantidade + ? WHERE id = ?";

    Connection conn = null;
    PreparedStatement pstm = null;

    try {
        conn = ConnectionFactory.getConnection();
        pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, quantidadeChegada); // 1ª interrogação: quanto chegou
        pstm.setInt(2, id);                // 2ª interrogação: qual o ID
        
        pstm.execute();

    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try {
            if (pstm != null) pstm.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public void retirarEstoque(int id, int quantidadeSaida) {
    String sql = "UPDATE tb_toner SET quantidade = quantidade - ? WHERE id = ?";
    
    Connection conn = null;
    PreparedStatement pstm = null;
    
    try {
        conn = ConnectionFactory.getConnection();
        pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, quantidadeSaida);
        pstm.setInt(2, id);
        
        pstm.execute();
        
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try {
            if (pstm != null) pstm.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public Toner buscarPorId(int id) {
    String sql = "SELECT * FROM tb_toner WHERE id = ?";
    Toner toner = null;
    
    Connection conn = null;
    PreparedStatement pstm = null;
    ResultSet rs = null;
    
    try {
        conn = ConnectionFactory.getConnection();
        pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        rs = pstm.executeQuery();
        
        if (rs.next()) {
            toner = new Toner();
            toner.setId(rs.getInt("id"));
            toner.setNomeToner(rs.getString("nome"));
            toner.setSetorImpressora(rs.getString("setor_impressora"));
            toner.setQuantidade(rs.getInt("quantidade"));
            toner.setMediaEstoque(rs.getInt("media_estoque"));
        }
        
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try {
            if (rs != null) rs.close();
            if (pstm != null) pstm.close();
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    return toner;
}

    
}