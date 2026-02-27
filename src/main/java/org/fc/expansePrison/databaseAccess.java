package org.fc.expansePrison;

import com.google.common.collect.BiMap;

import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;

public class databaseAccess implements GlobalVars {
    public static Connection connect(String filePath) {
        Connection conn = null;
        try {
            // db file path is relative to the project root or an absolute path
            String url = "jdbc:sqlite:" + filePath;

            // Establish the connection
            conn = DriverManager.getConnection(url);

            logger.info("Connection to SQLite database established.");

            // Use the resources within this block
            // No explicit close() calls needed; they are handled automatically
            // Resources are closed in reverse order of declaration (rs, then stmt, then conn)
        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage());
            server.shutdown();
        }
        return conn;
    }

    public static void createPrisonDB(Connection connection) {
        try {
            connection.createStatement().execute("CREATE TABLE IF NOT EXISTS enchantInfo (UUID String, enchantID int, enchantLevel int)");
            StringBuilder tableCreation = new StringBuilder("CREATE TABLE IF NOT EXISTS PrisonInfo (UUID String, ");
            for (int i = 0; i < prisonInfo.length(); i++) {
                tableCreation.append(prisonInfo.get(i)).append(" int");
                if (i != prisonInfo.length() - 1) tableCreation.append(", ");
            }
            tableCreation.append(")");
            connection.createStatement().execute(tableCreation.toString());
        }
        catch (SQLException e) {
            logger.log(Level.SEVERE, "Unable to create prison database.");
            logger.log(Level.SEVERE, e.getMessage());
            server.shutdown();
        }
    }

    public static ArrayList<Integer> pullPrisonData(Connection connection, String UUID, boolean playedBefore) {
        try {
            if (!playedBefore) {
                StringBuilder insertString = new StringBuilder("INSERT INTO PrisonInfo VALUES (?");
                for (int i = 0; i < prisonInfo.length(); i++) {
                    insertString.append(", 0");
                    if (i == prisonInfo.length() - 1) insertString.append(")");
                }
                PreparedStatement insert = connection.prepareStatement(insertString.toString());
                insert.setString(1, UUID);
                insert.execute();
            }
            ArrayList<Integer> playerInfo = new ArrayList<>();
            StringBuilder allDataString = new StringBuilder();
            for (int i = 0; i < prisonInfo.length(); i++) {
                allDataString.append(prisonInfo.get(i));
                if (i != prisonInfo.length() - 1) allDataString.append(", ");
            }
            PreparedStatement pull2 = connection.prepareStatement("SELECT " + allDataString + " FROM PrisonInfo WHERE UUID IS ?");
            pull2.setString(1, UUID);
            ResultSet rs2 = pull2.executeQuery();
            for (int i = 0; i < rs2.getMetaData().getColumnCount(); i++)
                playerInfo.add(rs2.getInt(i + 1));
            return playerInfo;
        }
        catch (SQLException e) {
            logger.log(Level.SEVERE, "Unable to pull prison data for player: %s".formatted(UUID));
            logger.log(Level.SEVERE, e.getMessage());
            server.shutdown();
        }
        return null;
    }

    public static Integer getInfoForUser(Connection connection, String UUID, String table, String info) {
        try {
            String stringforPS = "SELECT " + info + " FROM " + table + " WHERE UUID IS ?";
            PreparedStatement s = connection.prepareStatement(stringforPS);
            s.setString(1, UUID);
            ResultSet rs = s.executeQuery();
            return rs.getInt(info);
        }
        catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage());
            logger.log(Level.SEVERE, "Unable to field %s for player: %s".formatted(info, UUID));
        }
        return null;
    }

    public static boolean updateInfoForUser(Connection connection, String UUID, String table, String info, int value) {
        try {
            String stringforPS = "UPDATE " + table + " SET " + info + " = " + value + " WHERE UUID IS ?";
            PreparedStatement s = connection.prepareStatement(stringforPS);
            s.setString(1, UUID);
            s.executeUpdate();
            return true;
        }
        catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage());
            logger.log(Level.SEVERE, "Unable to field %s for player: %s".formatted(info, UUID));
        }
        return false;
    }

    public static boolean updateAllInfoForUser(Connection connection, String UUID, String table, ArrayList<Integer> value) {
        try {
            StringBuilder allDataString = new StringBuilder();
            for (int i = 0; i < prisonInfo.length(); i++) {
                allDataString.append(prisonInfo.get(i)).append(" = ").append(value.get(i));
                if (i != prisonInfo.length() - 1) allDataString.append(", ");
            }
            String stringforPS = "UPDATE " + table + " SET " + allDataString + " WHERE UUID IS ?";
            PreparedStatement s = connection.prepareStatement(stringforPS);
            s.setString(1, UUID);
            s.executeUpdate();
            return true;
        }
        catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage());
            logger.log(Level.SEVERE, "Unable to fix info for player: %s".formatted(UUID));
        }
        return false;
    }

    public static void close(Connection conn) {
        try {
            conn.close();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, e.getMessage());
        }
    }
}
