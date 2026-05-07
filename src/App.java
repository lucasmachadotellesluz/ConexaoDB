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
        System.out.print("Digite o  id do cliente: ");
        int id = leitor.nextInt();
        listarClientes(id);
        
    }


    // 2. Método para Consultar (SELECT)
    public static void listarClientes(int id) {
        String sql = "SELECT id_cliente, nome, endereco FROM cliente where id_cliente = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.execute();

            try (ResultSet rs = pstmt.executeQuery()) {
                if(rs.next()){
                    
                    String nome = rs.getString("nome");
                    String endereco = rs.getString("endereco");

                    System.out.printf("Nome: %s | Endereço: %s%n", nome, endereco);
                }
            }


        } catch (SQLException e) {
            System.err.println("Erro ao listar clientes: " + e.getMessage());
        }
    }
}
