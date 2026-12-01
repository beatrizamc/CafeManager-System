package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.ItemPedido;
import model.Pedido;
import model.Produto;
import service.GerenciadorPedidos;
import service.GerenciadorProdutos;

public class TelaPedidos extends JPanel {
    private GerenciadorPedidos gerenciadorPedidos;
    private GerenciadorProdutos gerenciadorProdutos;

    private JTextField txtNumero;
    private JTextField txtCliente;
    private JComboBox<String> cbProduto;
    private JTextField txtQuantidade;
    private JComboBox<String> cbStatus;
    private JCheckBox chkParaViagem;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaPedidos(GerenciadorPedidos gerenciadorPedidos, GerenciadorProdutos gerenciadorProdutos) {
        this.gerenciadorPedidos = gerenciadorPedidos;
        this.gerenciadorProdutos = gerenciadorProdutos;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        montarFormulario();
        montarTabela();
        montarBotoes();
        carregarProdutos();
        atualizarTabela();
    }

    private void montarFormulario() {
        JPanel painelForm = new JPanel(new GridLayout(6, 2, 8, 8));

        txtNumero = new JTextField();
        txtCliente = new JTextField();
        cbProduto = new JComboBox<>();
        txtQuantidade = new JTextField();
        String[] statusOpcoes = {"Em preparo", "Pronto", "Entregue"};
        cbStatus = new JComboBox<>(statusOpcoes);
        chkParaViagem = new JCheckBox("Sim", false);

        painelForm.add(new JLabel("Número do Pedido: "));
        painelForm.add(txtNumero);

        painelForm.add(new JLabel("Cliente: "));
        painelForm.add(txtCliente);

        painelForm.add(new JLabel("Produto: "));
        painelForm.add(cbProduto);

        painelForm.add(new JLabel("Quantidade: "));
        painelForm.add(txtQuantidade);

        painelForm.add(new JLabel("Status: "));
        painelForm.add(cbStatus);

        painelForm.add(new JLabel("Para viagem: "));
        painelForm.add(chkParaViagem);

        add(painelForm, BorderLayout.NORTH);
    }

    private void montarTabela() {
        String[] colunas = {"Número", "Cliente", "Produto", "Qtd", "Total (R$)", "Status", "Viagem"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modeloTabela);
        tabela.getSelectionModel().addListSelectionListener(e -> preencherCamposDaLinha());
        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    private void montarBotoes() {
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnAtualizar = new JButton("Atualizar");
        JButton btnRemover = new JButton("Remover");
        JButton btnLimpar = new JButton("Limpar");

        btnAdicionar.addActionListener(e -> adicionarPedido());
        btnAtualizar.addActionListener(e -> atualizarPedido());
        btnRemover.addActionListener(e -> removerPedido());
        btnLimpar.addActionListener(e -> limparCampos());

        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnRemover);
        painelBotoes.add(btnLimpar);

        add(painelBotoes, BorderLayout.SOUTH);
    }

    public void carregarProdutos() {
        Object selecionado = cbProduto.getSelectedItem();
        cbProduto.removeAllItems();

        ArrayList<Produto> produtos = gerenciadorProdutos.listar();
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            if (p.isDisponivel()) {
                cbProduto.addItem(p.getNome());
            }
        }

        if (selecionado != null) {
            cbProduto.setSelectedItem(selecionado);
        }
    }

    private Produto buscarProdutoPorNome(String nome) {
        ArrayList<Produto> produtos = gerenciadorProdutos.listar();
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).getNome().equals(nome)) {
                return produtos.get(i);
            }
        }
        return null;
    }

    private Pedido lerEValidarCampos() {
        String numTexto = txtNumero.getText().trim();
        String cliente = txtCliente.getText().trim();
        String qtdTexto = txtQuantidade.getText().trim();

        if (cbProduto.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Cadastre um produto disponível antes de criar um pedido.");
            return null;
        }

        if (numTexto.isEmpty() || cliente.isEmpty() || qtdTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos.");
            return null;
        }

        try {
            int numero = Integer.parseInt(numTexto);
            int quantidade = Integer.parseInt(qtdTexto);

            if (numero <= 0 || quantidade <= 0) {
                JOptionPane.showMessageDialog(this, "Número do pedido e quantidade devem ser maiores que zero.");
                return null;
            }

            String nomeProduto = (String) cbProduto.getSelectedItem();
            Produto produtoSelecionado = buscarProdutoPorNome(nomeProduto);
            if (produtoSelecionado == null) {
                JOptionPane.showMessageDialog(this, "Produto selecionado não encontrado.");
                return null;
            }

            ItemPedido item = new ItemPedido(produtoSelecionado, quantidade);
            double valorTotal = item.calcularSubtotal();
            String status = (String) cbStatus.getSelectedItem();
            boolean paraViagem = chkParaViagem.isSelected();

            return new Pedido(numero, cliente, nomeProduto, quantidade, valorTotal, status, paraViagem);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Número do pedido ou quantidade inválida.");
            return null;
        }
    }

    private void adicionarPedido() {
        Pedido p = lerEValidarCampos();
        if (p == null) return;

        if (gerenciadorPedidos.adicionar(p)) {
            atualizarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Pedido adicionado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Já existe um pedido com esse número.");
        }
    }

    private void atualizarPedido() {
        Pedido p = lerEValidarCampos();
        if (p == null) return;

        if (gerenciadorPedidos.atualizar(p)) {
            atualizarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Pedido atualizado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Pedido com o número digitado não encontrado.");
        }
    }

    private void removerPedido() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um pedido para remover.");
            return;
        }

        int numero = (int) modeloTabela.getValueAt(linha, 0);
        int confirma = JOptionPane.showConfirmDialog(
                this,
                "Deseja mesmo remover o pedido nº " + numero + "?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (confirma == JOptionPane.YES_OPTION) {
            gerenciadorPedidos.remover(numero);
            atualizarTabela();
            limparCampos();
        }
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        ArrayList<Pedido> lista = gerenciadorPedidos.listar();

        for (int i = 0; i < lista.size(); i++) {
            Pedido p = lista.get(i);
            Object[] linha = {
                p.getNumero(),
                p.getCliente(),
                p.getProduto(),
                p.getQuantidade(),
                String.format("%.2f", p.getValorTotal()),
                p.getStatus(),
                p.isParaViagem() ? "Sim" : "Não"
            };
            modeloTabela.addRow(linha);
        }
    }

    private void preencherCamposDaLinha() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) return;

        txtNumero.setText(modeloTabela.getValueAt(linha, 0).toString());
        txtCliente.setText(modeloTabela.getValueAt(linha, 1).toString());
        cbProduto.setSelectedItem(modeloTabela.getValueAt(linha, 2).toString());
        txtQuantidade.setText(modeloTabela.getValueAt(linha, 3).toString());
        cbStatus.setSelectedItem(modeloTabela.getValueAt(linha, 5).toString());
        chkParaViagem.setSelected(modeloTabela.getValueAt(linha, 6).toString().equals("Sim"));
    }

    private void limparCampos() {
        txtNumero.setText("");
        txtCliente.setText("");
        if (cbProduto.getItemCount() > 0) {
            cbProduto.setSelectedIndex(0);
        }
        txtQuantidade.setText("");
        cbStatus.setSelectedIndex(0);
        chkParaViagem.setSelected(false);
        tabela.clearSelection();
    }
}