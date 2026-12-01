# CafeManager

Sistema de gerenciamento para cafeteria desenvolvido em Java com interface gráfica (Swing) e persistência de dados em arquivos `.csv`.

## Funcionalidades

O sistema possui três módulos organizados em abas, todos com operações completas de **CRUD** (Adicionar, Listar, Atualizar e Remover) e validação dos campos:

- **Produtos:** Cadastro e controle do cardápio da cafeteria (código, nome, categoria, preço e disponibilidade). Os dados são salvos em `produtos.csv`.
- **Estoque:** Controle dos ingredientes (código, nome, unidade de medida, quantidade e alerta de reposição). Os dados são salvos em `estoque.csv`.
- **Pedidos:** Registro de pedidos dos clientes (número, cliente, produto selecionado do cardápio, quantidade, cálculo automático do valor total, status e opção para viagem). Os dados são salvos em `pedidos.csv`.

## Estrutura do Projeto

- `Main.java` — Ponto de entrada da aplicação.
- `src/model/` — Classes de modelo (`Produto`, `Ingredientes`, `Pedido`, `ItemPedido`).
- `src/persistence/` — Leitura e gravação dos dados em arquivos `.csv` (`ArquivoDeDados`).
- `src/service/` — Regras de negócio e CRUD (`GerenciadorProdutos`, `GerenciadorEstoque`, `GerenciadorPedidos`).
- `src/view/` — Telas em Java Swing (`TelaPrincipal`, `TelaProdutos`, `TelaEstoque`, `TelaPedidos`).

## Como Executar

1. Certifique-se de ter o **Java (JDK)** instalado na máquina.
2. Abra o terminal na pasta raiz do projeto (`CafeManager`) e compile os arquivos:
   ```bash
   javac -d bin -sourcepath src Main.java src/model/*.java src/persistence/*.java src/service/*.java src/view/*.java
   ```
3. Execute o programa:
   ```bash
   java -cp bin Main
   ```
   *(Também é possível abrir a pasta no VS Code ou em outra IDE Java e executar diretamente o arquivo `Main.java`.)*