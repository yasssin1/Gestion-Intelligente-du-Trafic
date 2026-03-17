package baseDonnees;

import java.sql.Connection;

public class TestDB {
    public static void main(String[] args) throws Exception {
        Connection conn = DBConnection.getInstance();
        System.out.println("Connected: " + !conn.isClosed());
    }
}