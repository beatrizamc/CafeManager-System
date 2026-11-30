package service;
import java.util.ArrayList;
import model.Produto;
import persistence.ArquivoDeDados;

public class GerenciadorProdutos {
        private ArrayList<Produto> produtos;

    public GerenciadorProdutos() {
        this.produtos = ArquivoDeDados.carregarProdutos();
    }

    public ArrayList<Produto> listar() {
        return produtos;
    }

    public boolean adicionar(Produto novo) {
        if (novo == null) {
            return false;
        }
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getCodigo() == novo.getCodigo()) {
                return false;
            }
        }
        produtos.add(novo);
        ArquivoDeDados.salvarProdutos(produtos);
        return true;
    }

    public boolean atualizar(Produto atualizado) {
        if (atualizado == null) {
            return false;
        }
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            if (p.getCodigo() == atualizado.getCodigo()) {
                p.setNome(atualizado.getNome());
                p.setCategoria(atualizado.getCategoria());
                p.setPreco(atualizado.getPreco());
                p.setDisponivel(atualizado.isDisponivel());
                ArquivoDeDados.salvarProdutos(produtos);
                return true;
            }
        }
        return false;
    }

    public boolean remover(int codigo) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getCodigo() == codigo) {
                produtos.remove(i);
                ArquivoDeDados.salvarProdutos(produtos);
                return true;
            }
        }
        return false;
    }
}
