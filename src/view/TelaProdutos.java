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
            btnAtualizar.addActionListener(e -> atualizarProduto());
            btnRemover.addActionListener(e -> removerProduto());
            btnLimpar.addActionListener(e -> limparCampos());

            painelBotoes.add(btnAdicionar);
            painelBotoes.add(btnAtualizar);
            painelBotoes.add(btnRemover);
            painelBotoes.add(btnLimpar);

            add(painelBotoes, BorderLayout.SOUTH);
        }

    private Produto lerEValidarCampos(){
        String codTexto = txtCodigo.getText().trim();
        String nome = txtNome.getText().trim();
        String precoTexto = txtPreco.getText().trim().replace(",", ".");
        if (codTexto.isEmpty() || nome.isEmpty() || precoTexto.isEmpty()){
            JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos.");
            return null;
        }

        try {
            int codigo = Integer.parseInt(codTexto);
            double preco = Double.parseDouble(precoTexto);

            if(codigo <= 0 || preco <= 0){
                JOptionPane.showMessageDialog(this, "O código e o preço devem ser maiores que zero.");
                return null;
            }

            String categoria = (String) cbCategoria.getSelectedItem();
            boolean disponivel = chkDisponivel.isSelected();
            return new Produto(codigo, nome, categoria, preco, disponivel);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Código ou preço inválido.");
            return null;
        }
    }

    private void adicionarProduto(){
        Produto p = lerEValidarCampos();
        if(p==null) return; 

        if (gerenciador.adicionar(p)){
            atualizarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Produto adicionado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Já existe um produto cadastrado com esse código.");
        }
    }

    private void atualizarProduto(){
        Produto p = lerEValidarCampos();
        if(p== null) return; 

        if(gerenciador.atualizar(p)){
            atualizarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Produto atualizado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Produto com o código digitado não encontrado.");
        }
    }

    private void removerProduto(){
       int linha = tabela.getSelectedRow();
       if(linha == -1){
        JOptionPane.showMessageDialog(this, "Selecione um produto para remover.");
        return;
       }

        int codigo = (int) modeloTabela.getValueAt(linha, 0);
        int confirma = JOptionPane.showConfirmDialog(this, "Deseja mesmo remover o produto de código " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);

        if (confirma == JOptionPane.YES_OPTION) {
            gerenciador.remover(codigo);
            atualizarTabela();
            limparCampos();
        }
    }

    private void atualizarTabela(){
        modeloTabela.setRowCount(0);
        ArrayList<Produto> lista = gerenciador.listar();
        for (int i = 0; i<lista.size(); i++){
            Produto p = lista.get(i);
            Object[] linha = {
                p.getCodigo(),
                p.getNome(),
                p.getCategoria(),
                String.format("%.2f", p.getPreco()),
                p.isDisponivel() ? "Sim" : "Não"
            };
            modeloTabela.addRow(linha);
        }
    }

    private void preencherCamposDaLinha(){
        int linha = tabela.getSelectedRow();
        if(linha == -1) return;
        txtCodigo.setText(modeloTabela.getValueAt(linha, 0).toString());
        txtNome.setText(modeloTabela.getValueAt(linha, 1).toString());
        cbCategoria.setSelectedItem(modeloTabela.getValueAt(linha, 2).toString());
        txtPreco.setText(modeloTabela.getValueAt(linha, 3).toString());
        chkDisponivel.setSelected(modeloTabela.getValueAt(linha, 4).toString().equals("Sim"));
    }

    private void limparCampos(){
        txtCodigo.setText("");
        txtNome.setText("");
        cbCategoria.setSelectedIndex(0);
        txtPreco.setText("");
        chkDisponivel.setSelected(true);
        tabela.clearSelection();
    }


}




    



