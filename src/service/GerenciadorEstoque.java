package service;
import java.util.ArrayList;
import model.Produto;
import model.Ingredientes;
import persistence.ArquivoDeDados;

public class GerenciadorEstoque {
    private ArrayList<Ingredientes> ingredientes;

    public GerenciadorEstoque(){
        this.ingredientes = ArquivoDeDados.carregarEstoque();
    }

    public ArrayList<Ingredientes> listar(){
        return ingredientes;
    }

    public boolean adicionar(Ingredientes novo){
        for(int i = 0; i< ingredientes.size(); i++){
            if(ingredientes.get(i).getCodigo() == novo.getCodigo()){
                return false;
            }
        }

        ingredientes.add(novo);
        ArquivoDeDados.salvarEstoque(ingredientes);
        return true;

    }

    public boolean atualizar(Ingredientes atualizado){
        for(int i = 0; i<ingredientes.size(); i++){
            Ingredientes ing = ingredientes.get(i);
            if(ing.getCodigo()== atualizado.getCodigo()){
                ing.setNome(atualizado.getNome());

                ing.setUnidadeDeMedida(atualizado.getUnidadeDeMedida());
                ing.setQuantidade(atualizado.getQuantidade());
                ing.setPrecisaRepor(atualizado.isPrecisaRepor());
                ArquivoDeDados.salvarEstoque(ingredientes);
                return true;
            }

            }
            return false;
        }

        public boolean remover(int codigo){
            for(int i; i<ingredientes.size(); i++){
                if(ingredientes.get(i).getCodigo() == codigo){
                    ingredientes.remove(i);
                    ArquivoDeDados.salvarEstoque(ingredientes);
                    return true;
                }
            }
            return false;
        }
    }
    
    
