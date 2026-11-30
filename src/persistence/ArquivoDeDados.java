package persistence;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import model.Ingredientes;
import model.Pedido;
import model.Produto;

public class ArquivoDeDados {
    private static final String ARQUIVO_PRODUTOS = "produtos.csv";
    private static final String ARQUIVO_ESTOQUE = "estoque.csv";
    private static final String ARQUIVO_PEDIDOS = "pedidos.csv";

    public static void salvarProdutos(ArrayList<Produto> lista) {
        if (lista == null) {
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_PRODUTOS, StandardCharsets.UTF_8))) {
            for (int i = 0; i < lista.size(); i++) {
                Produto p = lista.get(i);
                String linha = p.getCodigo() + ";" + p.getNome() + ";" + p.getCategoria()
                        + ";" + p.getPreco() + ";" + p.isDisponivel();
                writer.write(linha);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar produtos: " + e.getMessage());
        }
    }

    public static ArrayList<Produto> carregarProdutos() {
        ArrayList<Produto> lista = new ArrayList<>();
        File arquivo = new File(ARQUIVO_PRODUTOS);

        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo, StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linha.split(";", -1);
                if (partes.length < 5) {
                    continue;
                }

                try {
                    int codigo = Integer.parseInt(partes[0].trim());
                    String nome = partes[1];
                    String categoria = partes[2];
                    double preco = Double.parseDouble(partes[3].trim());
                    boolean disponivel = Boolean.parseBoolean(partes[4].trim());

                    Produto p = new Produto(codigo, nome, categoria, preco);
                    p.setDisponivel(disponivel);
                    lista.add(p);
                } catch (NumberFormatException e) {
                    System.out.println("Linha inválida em produtos: " + linha);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler produtos: " + e.getMessage());
        }

        return lista;
    }

    public static void salvarEstoque(ArrayList<Ingredientes> lista) {
        if (lista == null) {
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_ESTOQUE, StandardCharsets.UTF_8))) {
            for (int i = 0; i < lista.size(); i++) {
                Ingredientes ing = lista.get(i);
                String linha = ing.getCodigo() + ";" + ing.getNome() + ";" + ing.getQuantidade()
                        + ";" + ing.getUnidadeDeMedida() + ";" + ing.isPrecisaRepor();
                writer.write(linha);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar estoque: " + e.getMessage());
        }
    }

    public static ArrayList<Ingredientes> carregarEstoque() {
        ArrayList<Ingredientes> lista = new ArrayList<>();
        File arquivo = new File(ARQUIVO_ESTOQUE);

        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo, StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linha.split(";", -1);
                if (partes.length < 5) {
                    continue;
                }

                try {
                    int codigo = Integer.parseInt(partes[0].trim());
                    String nome = partes[1];
                    double quantidade = Double.parseDouble(partes[2].trim());
                    String unidade = partes[3];
                    boolean precisaRepor = Boolean.parseBoolean(partes[4].trim());

                    lista.add(new Ingredientes(codigo, nome, unidade, quantidade, precisaRepor));
                } catch (NumberFormatException e) {
                    System.out.println("Linha inválida em estoque: " + linha);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler estoque: " + e.getMessage());
        }

        return lista;
    }

    public static void salvarPedidos(ArrayList<Pedido> lista) {
        if (lista == null) {
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_PEDIDOS, StandardCharsets.UTF_8))) {
            for (int i = 0; i < lista.size(); i++) {
                Pedido p = lista.get(i);
                String linha = p.getNumero() + ";" + p.getCliente() + ";" + p.getProduto()
                        + ";" + p.getQuantidade() + ";" + p.getValorTotal()
                        + ";" + p.getStatus() + ";" + p.isParaViagem();
                writer.write(linha);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar pedidos: " + e.getMessage());
        }
    }

    public static ArrayList<Pedido> carregarPedidos() {
        ArrayList<Pedido> lista = new ArrayList<>();
        File arquivo = new File(ARQUIVO_PEDIDOS);

        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo, StandardCharsets.UTF_8))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linha.split(";", -1);
                if (partes.length < 7) {
                    continue;
                }

                try {
                    int numero = Integer.parseInt(partes[0].trim());
                    String cliente = partes[1];
                    String produto = partes[2];
                    int quantidade = Integer.parseInt(partes[3].trim());
                    double valorTotal = Double.parseDouble(partes[4].trim());
                    String status = partes[5];
                    boolean paraViagem = Boolean.parseBoolean(partes[6].trim());

                    lista.add(new Pedido(numero, cliente, produto, quantidade, valorTotal, status, paraViagem));
                } catch (NumberFormatException e) {
                    System.out.println("Linha inválida em pedidos: " + linha);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler pedidos: " + e.getMessage());
        }

        return lista;
    }
}