package com.example.loja;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.LinkedList;
import java.util.List;

import javax.swing.JOptionPane;

public class CadastrarUsuario {

    public CadastrarUsuario(){

    }

    public void adicionarUsuario(Usuario usuario) {
        ConnectionBD ssql = new ConnectionBD();
        PreparedStatement stmt = null;
        Connection conexao = null;
        try {
            conexao = ssql.getConection();
            stmt = conexao.prepareStatement("INSERT INTO USUARIO(id, nome, email) VALUES(?,?,?)");
            stmt.setInt(1, usuario.getId());
            stmt.setString(2, usuario.getNome());
            stmt.setString(3, usuario.getEmail());
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Um novo usuário foi cadastrado com sucesso!");
        }
        catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(null, "Algum dado informado já está cadastrado!\nPor favor, verifique e o altere!");
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        finally {
            ssql.close(stmt, conexao);
        }
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> listaRetorno = new LinkedList<>();

        ConnectionBD sqlBd = new ConnectionBD();
        ResultSet rs = null;
        PreparedStatement stmt = null;
        Connection conexao = null;
        try {
            conexao = sqlBd.getConection();
            stmt = conexao.prepareStatement("SELECT * FROM USUARIO");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario usuario = new Usuario(rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"));
                listaRetorno.add(usuario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            sqlBd.close(rs, stmt, conexao);
        }

        return listaRetorno;
    }

    public void atualizarDados(Usuario usuario) {
        ConnectionBD ssql = new ConnectionBD();
        PreparedStatement stmt = null;
        Connection conexao = null;
        try {
            conexao = ssql.getConection();
            stmt = conexao.prepareStatement("UPDATE USUARIO SET nome=?, email=? WHERE ID=?");
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setInt(3, usuario.getId()
            );
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(null, "Atualização efetuada com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ssql.close(stmt, conexao);
        }
    }

    public void deletarUsuario(int codigo) {
        ConnectionBD ssql = new ConnectionBD();
        PreparedStatement stmt = null;
        Connection conexao = null;
        try {
            conexao = ssql.getConection();
            stmt = conexao.prepareStatement("DELETE FROM USUARIO WHERE ID=?");
            stmt.setInt(1, codigo);
            stmt.executeUpdate();
        } 
        catch(java.sql.SQLIntegrityConstraintViolationException e){
            JOptionPane.showMessageDialog(null, "Não é possivel deletar um comprador que já efetuou uma compra!");
        }
        catch (SQLException e) {
            e.printStackTrace();
        } 
        finally {
            ssql.close(null, stmt, conexao);
        }
    }
}
