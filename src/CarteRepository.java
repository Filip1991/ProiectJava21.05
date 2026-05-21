

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CarteRepository {

    public void save(Carte carte) {

        String sql =
                "INSERT INTO carte(id, titlu, autor) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, carte.getId());
            ps.setString(2, carte.getTitlu());
            ps.setString(3, carte.getAutor());

            ps.executeUpdate();

            System.out.println("Carte salvata!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}