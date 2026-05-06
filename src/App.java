import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
// Configurações de conexão 
    private static final String URL = "jdbc:postgresql://localhost:5432/loja";
    private static final String USER = "postgres";
    private static final String PASS = "1234"; 

    public static void main(String[] args) {
        // Exemplo de uso
        Scanner leitor = new Scanner(System.in); 
        System.out.print("Digite o nome: ");
        String nome = leitor.nextLine();
        System.out.print("Digite o endereco: ");
        String endereco = leitor.nextLine();
        inserirCliente(nome, endereco);
        listarClientes();
    }

    // 1. Método para Inserir (INSERT)
    public static void inserirCliente(String nome, String endereco) {
        String sql = "INSERT INTO cliente (nome, endereco) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nome);
            pstmt.setString(2, endereco);
            pstmt.executeUpdate();

            System.out.println("Cliente inserido com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao inserir cliente: " + e.getMessage());
        }
    }

    // 2. Método para Consultar (SELECT)
    public static void listarClientes() {
        String sql = "SELECT id_cliente, nome, endereco FROM cliente";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()) {

            System.out.println("\n--- LISTA DE CLIENTES NO BANCO ---");
            while (rs.next()) {
                int id = rs.getInt("id_cliente");
                String nome = rs.getString("nome");
                String endereco = rs.getString("endereco");

                System.out.printf("ID: %d | Nome: %s | Endereço: %s%n", id, nome, endereco);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar clientes: " + e.getMessage());
        }
    }
}