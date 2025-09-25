package com.example.loja;

public class Usuario {
    private int id;
    private String nome;
    private String email;

    public Usuario(int id, String nome, String email){
        setId(id);
        setNome(nome);
        setEmail(email);
    }

    public Usuario(int id){
        setId(id);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
