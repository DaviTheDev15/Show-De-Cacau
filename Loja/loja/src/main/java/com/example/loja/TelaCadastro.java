package com.example.loja;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.text.*;

public class TelaCadastro extends JFrame{
    public TelaCadastro(){
        this.setTitle("Cadastrar Cliente");
        this.setSize(400,400);
        this.setLayout(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

        JLabel labelId = new JLabel();
        labelId.setText("Id");
        labelId.setBounds(86, 40, 50, 50);

        JTextField campoId = new JTextField();
        campoId.setBounds(100, 50,200, 30);

        ((AbstractDocument) campoId.getDocument()).setDocumentFilter(new FiltroNumerico());

        JLabel labelNome = new JLabel();
        labelNome.setText("Nome");
        labelNome.setBounds(63, 90, 50, 50);

        JTextField campoNome = new JTextField();
        campoNome.setBounds(100, 100, 200, 30);

        JLabel labelEmail = new JLabel();
        labelEmail.setText("Email");
        labelEmail.setBounds(64, 140, 50, 50);

        JTextField campoEmail = new JTextField();
        campoEmail.setBounds(100, 150, 200, 30);

        JButton botao = new JButton("Cadastrar");
        botao.setBounds(75, 250, 100, 50);

        JButton botao2 = new JButton("Fechar");
        botao2.setBounds(200, 250, 100, 50);


        botao.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try {
                    String text1 = campoId.getText();
                    if (text1.isEmpty()){
                        throw new IllegalArgumentException("O campo está vazio!");
                    }
                    int id = Integer.parseInt(text1);
                    String text2 = campoNome.getText();
                    if (text2.length() == 0){
                        throw new ExcecaoCampoVazio();
                    }
                    String text3 = campoEmail.getText();
                    if (text3.length() == 0){
                        throw new ExcecaoCampoVazio();
                    }
                    Usuario u = new Usuario(id, text2, text3);
                    CadastrarUsuario cadU = new CadastrarUsuario();
                    cadU.adicionarUsuario(u);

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

        this.add(labelId);
        this.add(campoId);
        this.add(labelNome);
        this.add(campoNome);
        this.add(labelEmail);
        this.add(campoEmail);
        this.add(botao);
        this.add(botao2);

        this.setVisible(true);
    }

    private class FiltroNumerico extends DocumentFilter {
        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (string.matches("\\d*")) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            if (text.matches("\\d*")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }
}
