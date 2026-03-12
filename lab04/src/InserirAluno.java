import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InserirAluno {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://db.ebrntkrtxkjdpuwpmdo.supabase.co:5432/postgres";
        String usuario = "postgres";
        String senha = "SUA_SENHA";

        try {

            Connection conn = DriverManager.getConnection(url, usuario, senha);
            Statement stmt = conn.createStatement();

            stmt.executeUpdate("INSERT INTO alunos (nome, idade) VALUES ('Pedro', 25)");

            System.out.println("Aluno inserido com sucesso!");

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}