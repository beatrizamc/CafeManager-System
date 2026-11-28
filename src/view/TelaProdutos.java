package view;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Produto;
import service.GerenciadorProdutos;

public class TelaProdutos extends JPanel {
    private GerenciadorProdutos gerenciador; 

    private JTextField txtCodigo;
    private JTextField txtNome;
    private JComboBox<String> cbCategoria;
    private JTextField txtPreco;
    private JCheckBox chkDisponivel;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaProdutos(GerenciadorProdutos gerenciador)
    {
        this.gerenciador = gerenciador; 
        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        montarFormulario();
        montarTabela();
        montarBotoes();
        atualizarTabela();
    }

    private void montarFormulario() {
        JPanel painelForm = new JPanel(new GridLayout(5,2,8,8));
        txtCodigo = new JTextField();
        txtNome = new JTextField();
        String[] categorias = {"Bebida Quente", "Bebida Gelada", "Salgado", "Doce"};
        cbCategoria = new JComboBox<>(categorias);
        txtPreco = new JTextField();
        chkDisponivel = new JCheckBox("Disponível no estoque", true);

        painelForm.add(new JLabel("Código: "));
        painelForm.add(txtCodigo);

        painelForm.add(new JLabel("Nome: "));
        painelForm.add(txtNome);

        painelForm.add(new JLabel("Categoria: "));
        painelForm.add(cbCategoria);

        painelForm.add(new JLabel("Preço: "));
        painelForm.add(txtPreco);

        painelForm.add(new JLabel("Status"));
        painelForm.add(chkDisponivel);

        add(painelForm, BorderLayout.NORTH);
    }

    private void montarTabela(){
        String[] colunas = {"Código", "Nome", "Categoria", "Preço", "Status"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
        @Override
        public boolean isCellEditable(int row, int column){
            return false;
        }
        };

        tabela = new JTable(modeloTabela);
        tabela.getSelectionModel().addListSelectionListener(e -> preencherCamposDaLinha());
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        }

        private void montarBotoes(){
            JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
            JButton btnAdicionar = new JButton("Adicionar");
            JButton btnAtualizar = new JButton("Atualizar");
            JButton btnRemover = new JButton("Remover");
            JButton btnLimpar = new JButton("Limpar");

            btnAdicionar.addActionListener(e -> adicionarProduto());
            btnAtualizar.addActionListener(e -> atualzarProduto());
            btnRemover.addActionListener(e -> removerProduto());
            btnLimpar.addActionListener(e -> limparCampos());

            painelBotoes.add(btnAdicionar);
            painelBotoes.add(btnAtualizar);
            painelBotoes.add(btnRemover);
            painelBotoes.add(btnLimpar);

            add(painelBotoes, BorderLayout.SOUTH);
        }
}




    



