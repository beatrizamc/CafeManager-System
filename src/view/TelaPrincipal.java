package view;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import service.GerenciadorProdutos;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal(){
        setTitle("CafeManager");
        setSize(750, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        GerenciadorProdutos gerenciadorProdutos = new GerenciadorProdutos();

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Produtos", new TelaProdutos(gerenciadorProdutos));

        add(abas);
        }
    
}
