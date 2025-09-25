package com.example.loja;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.*;

public class TelaEdicao extends JFrame{
    public TelaEdicao(Usuario au){
        this.setTitle("Atualizar Perfil");
        this.setSize(400,400);
        this.setLayout(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel labelNome = new JLabel();
        labelNome.setText("Nome");
        labelNome.setBounds(63, 90, 50, 50);

        JTextField campoNome = new JTextField();
        campoNome.setBounds(100, 100, 200, 30);
        campoNome.setText(au.getNome());

        JLabel labelEmail = new JLabel();
        labelEmail.setText("Email");
        labelEmail.setBounds(64, 140, 50, 50);

        JTextField campoEmail = new JTextField();
        campoEmail.setBounds(100, 150, 200, 30);
        campoEmail.setText(au.getEmail());

        JButton botao = new JButton("Atualizar");
        botao.setBounds(75, 250, 100, 50);

        JButton botao2 = new JButton("Fechar");
        botao2.setBounds(200, 250, 100, 50);

        botao.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try {
                    String text2 = campoNome.getText();
                    if (text2.length() == 0){
                        throw new ExcecaoCampoVazio();
                    }
                    String text3 = campoEmail.getText();
                    if (text3.length() == 0){
                        throw new ExcecaoCampoVazio();
                    }
                    Usuario u = new Usuario(au.getId(), text2, text3);
                    CadastrarUsuario cadU = new CadastrarUsuario();
                    cadU.atualizarDados(u);
                }
                catch (IllegalArgumentException t) {
                    JOptionPane.showMessageDialog(null, "O campo ID está vazio!\nPreencha-o antes de tentar adicionar!");
                }
                catch (ExcecaoCampoVazio cv){
                    JOptionPane.showMessageDialog(null,cv.getMessage());
                }
                catch (Exception e1) {
                    e1.printStackTrace();
                }
            }  
        });

        botao2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                dispose();
            }      
        });

        this.add(labelNome);
        this.add(campoNome);
        this.add(labelEmail);
        this.add(campoEmail);
        this.add(botao);
        this.add(botao2);

        this.setVisible(true);
    }
}