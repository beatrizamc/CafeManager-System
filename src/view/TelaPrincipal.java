package view;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import service.GerenciadorEstoque;
import service.GerenciadorPedidos;
import service.GerenciadorProdutos;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal() {
        setTitle("CafeManager");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        GerenciadorProdutos gerenciadorProdutos = new GerenciadorProdutos();
        GerenciadorEstoque gerenciadorEstoque = new GerenciadorEstoque();
        GerenciadorPedidos gerenciadorPedidos = new GerenciadorPedidos();

        TelaProdutos telaProdutos = new TelaProdutos(gerenciadorProdutos);
        TelaEstoque telaEstoque = new TelaEstoque(gerenciadorEstoque);
        TelaPedidos telaPedidos = new TelaPedidos(gerenciadorPedidos, gerenciadorProdutos);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Produtos", telaProdutos);
        abas.addTab("Estoque", telaEstoque);
        abas.addTab("Pedidos", telaPedidos);
        abas.addChangeListener(e -> telaPedidos.carregarProdutos());

        add(abas);
    }
}