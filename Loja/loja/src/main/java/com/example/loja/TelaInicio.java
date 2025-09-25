package com.example.loja;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.*;

public class TelaInicio extends JFrame{
    public TelaInicio(){
        this.setTitle("Inicio");
        this.setSize(400,400);
        this.setLayout(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon logo = new ImageIcon("C:\\Users\\daviu\\OneDrive\\Documentos\\Show de Cacau\\Loja\\loja\\src\\main\\java\\com\\example\\loja\\imagem\\logo.jpeg");

        JLabel label = new JLabel(logo);
        label.setBounds(95, 30, logo.getIconWidth(), logo.getIconHeight());

        JButton jButton = new JButton();
        jButton.setText("Entrar");
        jButton.setFocusable(false);
        jButton.setBounds(150, 250, 100, 50);

        jButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                TelaPrincipal tp = new TelaPrincipal();
                tp.setVisible(true);
                dispose();
            }      
            
        });

        this.add(label);
        this.add(jButton);
        this.setVisible(true);

    }
    

    public static void main(String[] args) {
        @SuppressWarnings("unused")
        TelaInicio ti = new TelaInicio();
    }
}
