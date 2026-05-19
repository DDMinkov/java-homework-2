package com.homework;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseInitService {
    public static void main(String[] args) {
        String filePath = "sql/init_db.sql";
        
        try (Connection conn = Database.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {
            
            String sql = Files.readString(Paths.get(filePath));
            
            stmt.executeUpdate(sql);
            System.out.println("Базу даних успішно проініціалізовано файлом: " + filePath);
            
        } catch (IOException e) {
            System.err.println("Не вдалося прочитати файл: " + filePath + ". Перевірте шлях.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Помилка виконання SQL запиту ініціалізації.");
            e.printStackTrace();
        }
    }
}