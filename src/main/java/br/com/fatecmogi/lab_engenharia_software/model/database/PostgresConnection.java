package br.com.fatecmogi.lab_engenharia_software.model.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public abstract class PostgresConnection {
  public static Connection getConnection() {
    try {
      Class.forName("org.postgresql.Driver");
      return DriverManager.getConnection(
          System.getenv("DB_URL"),
          System.getenv("DB_USER"),
          System.getenv("DB_PASSWORD")
      );
    } catch (Exception e) {
      throw new RuntimeException(e.getMessage());
    }
  }

  public static void testConnection() {
    try {
      System.out.println(
          DriverManager.getConnection(
              System.getenv("DB_URL"),
              System.getenv("DB_USER"),
              System.getenv("DB_PASSWORD")
          ).isValid(2)
      );
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
}