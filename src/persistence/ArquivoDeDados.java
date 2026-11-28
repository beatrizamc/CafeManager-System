package persistence;
import java.io.*;
import java.util.ArrayList;
import model.Produto;

public class ArquivoDeDados {
    private static final String ARQUIVO_PRODUTOS = "produtos.csv";
    public static void salvarProdutos(ArrayList<Produto> lista){
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_PRODUTOS));
            for (int i = 0; i < lista.size(); i++){
                Produto p  lista.get(i);
                String linha = p.getCodigo() + ";" + p.getNome() + ";" + p.getCategoria() + ";" + p.getPreco() + ";" + p.isDisponivel();
                writer.write(linha);
                writer.newLine();
            }
            writer.close();
        } catch(IOException e){
            System.out.println("Erro ao salvar produtos: " + e.getMessage());
        }
    }
    
        public static ArrayList<Produto> carregarProdutos() {
        ArrayList<Produto> lista = new ArrayList<>();
        File arquivo = new File(ARQUIVO_PRODUTOS);

        if (!arquivo.exists()) {
            return lista; 
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(arquivo));
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;

                String[] partes = linha.split(";");
                int codigo = Integer.parseInt(partes[0]);
                String nome = partes[1];
                String categoria = partes[2];
                double preco = Double.parseDouble(partes[3]);
                boolean disponivel = Boolean.parseBoolean(partes[4]);

                lista.add(new Produto(codigo, nome, categoria, preco, disponivel));
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler produtos: " + e.getMessage());
        }

        return lista;
    }
}
