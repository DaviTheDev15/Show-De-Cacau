package com.example.loja;

public class ExcecaoCampoVazio extends Exception{
    
    public ExcecaoCampoVazio(){
        super("Algum campo ainda está vazio!\nPor favor, preencha o antes de tentar registrar!");
    }
}
