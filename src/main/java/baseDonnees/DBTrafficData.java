package baseDonnees;

import java.sql.*;

public class DBTrafficData {

    public static void insert(String routeName, int nbVehicules, int pollutionNiveau) {
        String sql = "INSERT INTO traffic_data (route_name, nb_vehicules, pollution_niveau) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getInstance();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, routeName);
            stmt.setInt(2, nbVehicules);
            stmt.setInt(3, pollutionNiveau);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}