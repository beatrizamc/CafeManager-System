package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Ingredientes;
import service.GerenciadorEstoque;

public class TelaEstoque extends JPanel {
    private GerenciadorEstoque gerenciador;

    private JTextField txtCodigo;
    private JTextField txtNome;
    private JComboBox<String> cbUnidade;
    private JTextField txtQuantidade;
    private JCheckBox chkPrecisaRepor;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    public TelaEstoque(GerenciadorEstoque gerenciador) {
        this.gerenciador = gerenciador;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        montarFormulario();
        montarTabela();
        montarBotoes();
        atualizarTabela();
    }

    private void montarFormulario() {
        JPanel painelForm = new JPanel(new GridLayout(5, 2, 8, 8));

        txtCodigo = new JTextField();
        txtNome = new JTextField();
        String[] unidades = {"g", "kg", "ml", "L", "un"};
        cbUnidade = new JComboBox<>(unidades);
        txtQuantidade = new JTextField();
        chkPrecisaRepor = new JCheckBox("Precisa repor", false);

        painelForm.add(new JLabel("Código: "));
        painelForm.add(txtCodigo);

        painelForm.add(new JLabel("Ingrediente: "));
        painelForm.add(txtNome);

        painelForm.add(new JLabel("Unidade de medida: "));
        painelForm.add(cbUnidade);

        painelForm.add(new JLabel("Quantidade: "));
        painelForm.add(txtQuantidade);

        painelForm.add(new JLabel("Alerta: "));
        painelForm.add(chkPrecisaRepor);

        add(painelForm, BorderLayout.NORTH);
    }

    private void montarTabela() {
        String[] colunas = {"Código", "Ingrediente", "Unidade", "Quantidade", "Precisa Repor"};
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

        btnAdicionar.addActionListener(e -> adicionarIngrediente());
        btnAtualizar.addActionListener(e -> atualizarIngrediente());
        btnRemover.addActionListener(e -> removerIngrediente());
        btnLimpar.addActionListener(e -> limparCampos());

        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnRemover);
        painelBotoes.add(btnLimpar);

        add(painelBotoes, BorderLayout.SOUTH);
    }

    private Ingredientes lerEValidarCampos() {
        String codTexto = txtCodigo.getText().trim();
        String nome = txtNome.getText().trim();
        String qtdTexto = txtQuantidade.getText().trim().replace(",", ".");

        if (codTexto.isEmpty() || nome.isEmpty() || qtdTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos.");
            return null;
        }

        try {
            int codigo = Integer.parseInt(codTexto);
            double quantidade = Double.parseDouble(qtdTexto);

            if (codigo <= 0 || quantidade < 0) {
                JOptionPane.showMessageDialog(this, "O código deve ser maior que zero e a quantidade não pode ser negativa.");
                return null;
            }

            String unidade = (String) cbUnidade.getSelectedItem();
            boolean precisaRepor = chkPrecisaRepor.isSelected();
            return new Ingredientes(codigo, nome, unidade, quantidade, precisaRepor);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Código ou quantidade inválida.");
            return null;
        }
    }

    private void adicionarIngrediente() {
        Ingredientes ing = lerEValidarCampos();
        if (ing == null) return;

        if (gerenciador.adicionar(ing)) {
            atualizarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Ingrediente adicionado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Já existe um ingrediente cadastrado com esse código.");
        }
    }

    private void atualizarIngrediente() {
        Ingredientes ing = lerEValidarCampos();
        if (ing == null) return;

        if (gerenciador.atualizar(ing)) {
            atualizarTabela();
            limparCampos();
            JOptionPane.showMessageDialog(this, "Ingrediente atualizado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Ingrediente com o código digitado não encontrado.");
        }
    }

    private void removerIngrediente() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um ingrediente para remover.");
            return;
        }

        int codigo = (int) modeloTabela.getValueAt(linha, 0);
        int confirma = JOptionPane.showConfirmDialog(
                this,
                "Deseja mesmo remover o ingrediente de código " + codigo + "?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (confirma == JOptionPane.YES_OPTION) {
            gerenciador.remover(codigo);
            atualizarTabela();
            limparCampos();
        }
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        ArrayList<Ingredientes> lista = gerenciador.listar();

        for (int i = 0; i < lista.size(); i++) {
            Ingredientes ing = lista.get(i);
            Object[] linha = {
                ing.getCodigo(),
                ing.getNome(),
                ing.getUnidadeDeMedida(),
                String.format("%.2f", ing.getQuantidade()),
                ing.isPrecisaRepor() ? "Sim" : "Não"
            };
            modeloTabela.addRow(linha);
        }
    }

    private void preencherCamposDaLinha() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) return;

        txtCodigo.setText(modeloTabela.getValueAt(linha, 0).toString());
        txtNome.setText(modeloTabela.getValueAt(linha, 1).toString());
        cbUnidade.setSelectedItem(modeloTabela.getValueAt(linha, 2).toString());
        txtQuantidade.setText(modeloTabela.getValueAt(linha, 3).toString());
        chkPrecisaRepor.setSelected(modeloTabela.getValueAt(linha, 4).toString().equals("Sim"));
    }

    private void limparCampos() {
        txtCodigo.setText("");
        txtNome.setText("");
        cbUnidade.setSelectedIndex(0);
        txtQuantidade.setText("");
        chkPrecisaRepor.setSelected(false);
        tabela.clearSelection();
    }
}