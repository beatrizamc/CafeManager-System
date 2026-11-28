package model;

public class Produto {
    private int codigo;
    private String nome;
    private String categoria;
    private double preco; 

public Produto(int codigo, String nome, String categoria, double preco){
    this.codigo = codigo;
    this.nome = nome;
    this.categoria = categoria;
    this.preco = preco;
}

public String getNome(){
    return  nome;
}
 public String getCategoria(){
    return categoria;
 }
 public double getPreco(){
    return preco;
 }
 public void setPreco(double preco){
    this.preco = preco;
 }
}
