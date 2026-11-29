# Sistema de Controle de Estoque

Aplicação de console em Java para cadastrar produtos e controlar o estoque. O sistema identifica cada produto por um código e usa SQLite para guardar os cadastros e os saldos entre execuções.

## Funcionalidades

- Cadastrar produtos com código automático e estoque inicial zero.
- Registrar entradas e vendas pelo código do produto.
- Consultar o código, o nome e o saldo de cada produto.
- Validar entradas do usuário e recusar vendas quando o saldo é insuficiente.
- Carregar os produtos e seus saldos ao abrir o programa.

## Tecnologias

- **Java 21** para a aplicação.
- **SQLite** para armazenar os dados em um arquivo local.
- **JDBC** para conectar o Java ao banco de dados.
- **Maven** para gerenciar o driver SQLite.

## Como executar

1. Abra a pasta do projeto no IntelliJ IDEA.
2. Importe o `pom.xml` como projeto Maven e aguarde o download da dependência.
3. Selecione o JDK 21 nas configurações do projeto.
4. Abra `src/Main.java` e execute o método `main` pelo botão verde ao lado dele.

Na primeira execução, o programa cria o arquivo `estoque.db` no diretório de execução e adiciona dois produtos de exemplo: Mouse USB com 15 unidades e Teclado USB com 8.

## Exemplo de uso

1. Escolha `4 - Cadastrar produto` e digite `Cabo HDMI`. Anote o código mostrado.
2. Escolha `2 - Registrar entrada`, informe o código e adicione `5` unidades.
3. Escolha `1 - Registrar venda`, informe o mesmo código e venda `2` unidades.
4. Escolha `3 - Consultar estoque` e confira se o Cabo HDMI está com `3` unidades.
5. Saia com `0`, execute o programa novamente e consulte o estoque para confirmar que o saldo foi salvo.

## Estrutura do código

| Arquivo | Responsabilidade |
| --- | --- |
| `src/Main.java` | Exibe o menu, lê as opções e valida as operações. |
| `src/Produto.java` | Representa um produto com código, nome e quantidade em estoque. |
| `src/BancoDeDados.java` | Inicializa o SQLite, cadastra e lista produtos e atualiza os saldos. |
| `pom.xml` | Configura a compilação e a dependência do SQLite. |