package com.example.loja;

public class Produto {
    private int id;
    private String nomeProduto;
    private String sabor;
    private float preco;

    public Produto(int id, String nomeProduto, String sabor, float preco){
        setId(id);
        setNomeProduto(nomeProduto);
        setPreco(preco);
        setSabor(sabor);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setNomeProduto(String nome) {
        this.nomeProduto = nome;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public float getPreco() {
        return preco;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public String getSabor() {
        return sabor;
    }
}
