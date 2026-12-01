package nagusia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;

public class GertaerakBerreskuratuJDBC {

    public static void main(String[] args) {
        Connection c;
        Statement s;
        ResultSet rs;
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mariadb://localhost:3306/gertaerak", "root", "admin");
            s = c.createStatement();
            rs = s.executeQuery("SELECT * FROM logingertaera");
            System.out.println("LOGINGERTAERA (ID, DESKRIBAPENA, DATA)");
            while (rs.next()) {
                Long id = rs.getLong("id");
                String deskribapena = rs.getString("deskribapena");
                Date data = rs.getDate("data");
                System.out.println(id + " / " + deskribapena + " / " + data);
            }
            rs.close();
            s.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static String getErabiltzaileaJDBC(eredua.domeinua.Erabiltzailea e) {
        Connection c;
        PreparedStatement s;
        ResultSet rs;
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mariadb://localhost/gertaerak", "root", "admin");
            s = c.prepareStatement("SELECT * FROM erabiltzailea WHERE izena=?");
            s.setString(1, e.getIzena());
            rs = s.executeQuery();
            if (rs.next()) {
                return rs.getString("izena") + "/" + rs.getString("pasahitza") + "/" + rs.getString("mota");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return "--/--/--";
    }
}