package model;

public class Ingredientes {
    private int codigo;
    private String nome;
    private String unidade_de_medida;
    private double quantidade; 
    private boolean precisaRepor;

public Ingredientes(int codigo, String nome, String unidade_de_medida, double quantidade, boolean precisaRepor){
    this.codigo = codigo;
    this.nome = nome;
    this.unidade_de_medida = unidade_de_medida;
    this.quantidade = quantidade;
    this.precisaRepor = precisaRepor;
}

public int getCodigo(){
    return codigo;
}

public String getNome(){
    return nome;

}

public String getUnidadeDeMedida(){
    return unidade_de_medida;

}

public double getQuantidade(){
    return quantidade;

}

public boolean isPrecisaRepor(){
    return precisaRepor;
}

public void setNome(){
    this.nome = nome;
}

public void setQuantidade(){
    this.quantidade = quantidade;
}

public void setUnidade(){
    this.unidade_de_medida = unidade_de_medida;
}

public void setPrecisaRepor(boolean precisaRepor){
    this.precisaRepor = precisaRepor;

}

}
