import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://aws-0-us-west-2.pooler.supabase.com:5432/postgres";
        String usuario = "postgres.ebrnntkrtxkjdpupwmdo";
        String senha = "Belinha2997";

        try {

            Connection conn = DriverManager.getConnection(url, usuario, senha);
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM alunos");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("nome") + " - " +
                    rs.getInt("idade")
                );

            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}