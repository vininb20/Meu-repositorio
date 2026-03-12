import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class AtualizarAluno {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://db.ebrntkrtxkjdpuwpmdo.supabase.co:5432/postgres";
        String usuario = "postgres";
        String senha = "SUA_SENHA";

        try {

            Connection conn = DriverManager.getConnection(url, usuario, senha);
            Statement stmt = conn.createStatement();

            stmt.executeUpdate("UPDATE alunos SET idade = 30 WHERE id = 1");

            System.out.println("Aluno atualizado!");

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}