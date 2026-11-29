import java.sql.*;
import java.util.ArrayList;

public class BancoDeDados {

    public static void inicializar() throws SQLException {

        String sql = """
                CREATE TABLE IF NOT EXISTS produtos (
                    codigo INTEGER PRIMARY KEY,
                    nome TEXT NOT NULL,
                    quantidade_em_estoque INTEGER NOT NULL CHECK (quantidade_em_estoque >= 0)
                )
                """;

        try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:estoque.db");
             Statement comando = conexao.createStatement()) {
            comando.executeUpdate(sql);

            comando.executeUpdate("""
                    INSERT INTO produtos (codigo, nome, quantidade_em_estoque)
                    VALUES (1, 'Mouse USB', 15), (2, 'Teclado USB', 8)
                    ON CONFLICT(codigo) DO NOTHING
                    """);
        }
    }

    public static int cadastrarProduto(String nome) throws SQLException {
        String sql = """
                INSERT INTO produtos (codigo, nome, quantidade_em_estoque)
                SELECT COALESCE(MAX(codigo), 2) + 1, ?, 0
                FROM produtos
                RETURNING codigo
                """;

        try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:estoque.db");
             var comando = conexao.prepareStatement(sql)) {
            comando.setString(1, nome);

            try (var resultado = comando.executeQuery()) {
                resultado.next();
                return resultado.getInt("Codigo");
            }
        }
    }

    public static ArrayList<Produto> listarProdutos() throws SQLException {
        ArrayList<Produto> produtos = new ArrayList<>();

        String sql = """
                SELECT codigo, nome, quantidade_em_estoque
                FROM produtos
                ORDER BY codigo
                """;

        try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:estoque.db");
             Statement comando = conexao.createStatement();
             var resultado = comando.executeQuery(sql)) {

            while (resultado.next()) {
                produtos.add(new Produto(
                        resultado.getInt("codigo"),
                        resultado.getString("Nome"),
                        resultado.getInt("quantidade_em_estoque")
                ));
            }
        }
        return produtos;

    }

    public static void atualizarSaldo(int codigo, int novoSaldo) throws SQLException {
        String sql = """
                UPDATE produtos
                SET quantidade_em_estoque = ?
                WHERE codigo = ?
                """;

        try (Connection conexao = DriverManager.getConnection("jdbc:sqlite:estoque.db");
             var comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, novoSaldo);
            comando.setInt(2, codigo);

            if (comando.executeUpdate() == 0) {
                throw new SQLException("Produto não encontrado no banco.");
            }
        }
    }

}
