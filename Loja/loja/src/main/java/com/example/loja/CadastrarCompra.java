package com.example.loja;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import javax.swing.JOptionPane;

public class CadastrarCompra {
    public CadastrarCompra(){
    }

    public void adicionarCompra(int id, Usuario u, int idproduto, int quantidade) {
        ConnectionBD ssql = new ConnectionBD();
        PreparedStatement stmt = null;
        Connection conexao = null;

        try {
            conexao = ssql.getConection();
            stmt = conexao.prepareStatement("INSERT INTO USUARIOPRODUTO(id, idusuario, idproduto, quantidade) VALUES(?,?,?,?)");
            stmt.setInt(1, id);
            stmt.setInt(2, u.getId());
            stmt.setInt(3, idproduto);
            stmt.setInt(4, quantidade);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Uma nova compra foi cadastrada!");
        }
        catch (SQLIntegrityConstraintViolationException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "O ID já está cadastrado ou o ID do Produto não corresponde a nenhum produto!\nPor favor, verifique e o altere!");
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            ssql.close(stmt, conexao);
        }
    }
}
