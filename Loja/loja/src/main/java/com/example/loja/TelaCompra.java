package com.example.loja;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.*;
import javax.swing.text.*;

public class TelaCompra extends JFrame{
    public TelaCompra(Usuario au){

        this.setTitle("Registrar Compra");
        this.setSize(400,400);
        this.setLayout(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel labelUsuario = new JLabel();
        labelUsuario.setText("Comprador: " + au.getNome() + " \nID: " + au.getId());
        labelUsuario.setBounds(100, -30, 200, 100);

        JLabel labelId = new JLabel();
        labelId.setText("ID");
        labelId.setBounds(86, 40, 200, 50);

        JTextField campoId = new JTextField();
        campoId.setBounds(100, 50,200, 30);

        ((AbstractDocument) campoId.getDocument()).setDocumentFilter(new FiltroNumerico());

        JLabel labelIdProduto = new JLabel();
        labelIdProduto.setText("ID do Produto");
        labelIdProduto.setBounds(19, 90, 200, 50);

        JTextField campoIdProduto = new JTextField();
        campoIdProduto.setBounds(100, 100,200, 30);

        ((AbstractDocument) campoIdProduto.getDocument()).setDocumentFilter(new FiltroNumerico());

        JLabel LabelQuantidade = new JLabel();
        LabelQuantidade.setText("Quantidade");
        LabelQuantidade.setBounds(32, 140, 200, 50);

        JTextField campoQuantidade = new JTextField();
        campoQuantidade.setBounds(100, 150, 200, 30);

        ((AbstractDocument) campoQuantidade.getDocument()).setDocumentFilter(new FiltroNumerico());

        JButton botao = new JButton("Registrar");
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
                    String text2 = campoQuantidade.getText();
                    if (text2.length() == 0){
                        throw new ExcecaoCampoVazio();
                    }
                    String text3 = campoIdProduto.getText();
                    if (text3.length() == 0){
                        throw new ExcecaoCampoVazio();
                    }
                    int idProduto = Integer.parseInt(text3);
                    int quantidade = Integer.parseInt(text2);
                    CadastrarCompra cc = new CadastrarCompra();
                    cc.adicionarCompra(id, au, idProduto, quantidade);
                }
                catch (IllegalArgumentException t) {
                    JOptionPane.showMessageDialog(null, "O campo ID está vazio!\nPreencha-o antes de tentar adicionar");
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

        this.add(labelUsuario);
        this.add(labelId);
        this.add(campoId);
        this.add(labelIdProduto);
        this.add(campoIdProduto);
        this.add(LabelQuantidade);
        this.add(campoQuantidade);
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

