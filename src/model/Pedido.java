package model;
public class Pedido {
    private int numero;
    private String cliente;
    private String produto;
    private int quantidade;
    private double valorTotal;
    private String status;
    private boolean paraViagem; 

public Pedido(int numero, String cliente, String produto, int quantidade, double valorTotal, String status, boolean paraViagem){
    this.numero = numero;
    this.cliente = cliente;
    this.produto = produto;
    this.quantidade = quantidade;
    this.valorTotal = valorTotal;
    this.status = status;
    this.paraViagem = paraViagem;
}

public int getNumero(){
    return numero;
}

public String getCliente(){
    return cliente;

}

public String getProduto(){
    return produto;
}

public int getQuantidade(){
    return quantidade;
}

public double getValorTotal(){
    return valorTotal;
}

public String getStatus(){
    return status;
}

public boolean isParaViagem(){
    return paraViagem;
}

public void setCliente(String cliente){
    this.cliente = cliente;
}

public void setProduto(String produto){
    this.produto = produto;

}

public void setQuantidade(int quantidade){
    this.quantidade = quantidade;
}

public void setValorTotal(double valorTotal){
    this.valorTotal = valorTotal;
}

public void setStatus(String status){
    this.status = status;
}
public void setParaViagem(boolean paraViagem){
    this.paraViagem = paraViagem;

}

}
    

