package com.homework;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabasePopulateService {
    public static void main(String[] args) {
        String filePath = "sql/populate_db.sql";
        
        try (Connection conn = Database.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {
            
            String sql = Files.readString(Paths.get(filePath));
            stmt.executeUpdate(sql);
            System.out.println("Таблиці успішно заповнено даними з файлу: " + filePath);
            
        } catch (IOException e) {
            System.err.println("Не вдалося прочитати файл: " + filePath);
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Помилка виконання SQL запиту наповнення.");
            e.printStackTrace();
        }
    }
}