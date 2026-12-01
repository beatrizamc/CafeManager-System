package service;
import java.util.ArrayList;
import model.Produto;
import model.Ingredientes;
import model.Pedido;
import persistence.ArquivoDeDados;

public class GerenciadorPedidos {
    private ArrayList<Pedido> pedidos;

    public GerenciadorPedidos(){
        this.pedidos = ArquivoDeDados.carregarPedidos();
    }
    public ArrayList<Pedido> listar(){
        return pedidos;
    }

    public boolean adicionar(Pedido novo){
        for(int i = 0; i<pedidos.size(); i++){
            if(pedidos.get(i).getNumero()== novo.getNumero()){
                return false;
            }
        }

        pedidos.add(novo);
        ArquivoDeDados.salvarPedidos(pedidos);
        return true;
    }
    public boolean atualizar(Pedido atualizado){
        for(int i = 0; i<pedidos.size(); i++){
            Pedido p = pedidos.get(i);
            if(p.getNumero() == atualizado.getNumero())
{
                p.setCliente(atualizado.getCliente());
                p.setProduto(atualizado.getProduto());
                p.setQuantidade(atualizado.getQuantidade());
                p.setValorTotal(atualizado.getValorTotal());
                p.setStatus(atualizado.getStatus());
                p.setParaViagem(atualizado.isParaViagem());
                ArquivoDeDados.salvarPedidos(pedidos);
                return true;
        }
    }
return false;

}
public boolean remover(int numero){
    for (int i = 0; i < pedidos.size(); i++){
        if(pedidos.get(i).getNumero()== numero){
            pedidos.remove(i);
            ArquivoDeDados.salvarPedidos(pedidos);
            return true;
        }
    }
    return false;
}
}