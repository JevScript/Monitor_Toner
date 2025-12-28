package br.com.estoque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import br.com.estoque.model.ConnectionFactory;

public class UsuarioDao {

    public List<String> listarEmailsDestinatarios() {
        
        List<String> listaEmails = new ArrayList<String>();
        String sql = "SELECT email FROM tb_usuario";
        
        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rs = null;
        
        try {
            conn = ConnectionFactory.getConnection();
            pstm = conn.prepareStatement(sql);
            rs = pstm.executeQuery();
            
            while(rs.next()) {
                listaEmails.add(rs.getString("email"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if(rs != null) rs.close();
                if(pstm != null) pstm.close();
                if(conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        return listaEmails;
    }
}