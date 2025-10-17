package com.etihad.crm.generic.databaseutlity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.etihad.crm.generic.fileutility.FileUtility;
import com.mysql.cj.jdbc.Driver;

/**
 * DataBaseUtility - Central utility class for database operations
 * @author Manish
 */
public class DataBaseUtility {

    private Connection con;
    private FileUtility fLib = new FileUtility();

    /** Connect to database using provided credentials */
    public void getDbConnection(String url, String username, String password) throws SQLException {
        Driver driver = new Driver();
        DriverManager.registerDriver(driver);
        con = DriverManager.getConnection(url, username, password);
        System.out.println("=== Database connected ===");
    }

    /** Connect to database using properties file */
    public void getDbConnection() throws Exception {
        String DBURL = fLib.getDataFromPropertiesFile("url");
        String DBUSERNAME = fLib.getDataFromPropertiesFile("username");
        String DBPASSWORD = fLib.getDataFromPropertiesFile("password");

        getDbConnection(DBURL, DBUSERNAME, DBPASSWORD);
    }

    /** Close database connection */
    public void closeDbConnection() {
        if (con != null) {
            try {
                con.close();
                System.out.println("=== Database disconnected ===");
            } catch (SQLException e) {
                System.err.println("Error closing DB connection: " + e.getMessage());
            }
        }
    }

    /** Execute SELECT query */
    public ResultSet executeSelectQuery(String query) throws SQLException {
        Statement stat = con.createStatement();
        return stat.executeQuery(query);
    }

    /** Execute INSERT/UPDATE/DELETE query */
    public int executeNonSelectQuery(String query) throws SQLException {
        Statement stat = con.createStatement();
        return stat.executeUpdate(query);
    }

    /** Verify if expected data is available in database */
    public String verifyDbData(String dbURL, String userName, String password, String query, String columnName, String expectedData) throws SQLException {
        String actualData = null;
        boolean flag = false;

        try (Connection conn = DriverManager.getConnection(dbURL, userName, password);
             Statement stat = conn.createStatement();
             ResultSet result = stat.executeQuery(query)) {

            while (result.next()) {
                actualData = result.getString(columnName);
                if (actualData.equalsIgnoreCase(expectedData)) {
                    System.out.println(expectedData + " is available in DB");
                    flag = true;
                    break;
                }
            }

            if (!flag) {
                System.out.println(expectedData + " is not available in DB");
            }

        } catch (SQLException e) {
            System.err.println("DB verification failed: " + e.getMessage());
            throw e;
        }

        return actualData;
    }

    /** Getter for connection */
    public Connection getConnection() {
        return con;
    }
}
