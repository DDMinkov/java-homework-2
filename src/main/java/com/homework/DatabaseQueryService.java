package com.homework;

import com.homework.dto.MaxProjectCountClient;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        List<MaxProjectCountClient> list = new ArrayList<>();
        String filePath = "sql/find_max_projects_client.sql";

        Connection conn = Database.getInstance().getConnection();

        try (Statement stmt = conn.createStatement()) {

            String sql = Files.readString(Paths.get(filePath));
            try (ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    String name = rs.getString("name");
                    int projectCount = rs.getInt("project_count");
                    list.add(new MaxProjectCountClient(name, projectCount));
                }
            }
        } catch (IOException | SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<MaxProjectCountClient> findClientsWithProjectsGreaterThan(int minProjects) {
        List<MaxProjectCountClient> list = new ArrayList<>();
        String sql = "SELECT client.name, COUNT(project.id) AS project_count FROM client " +
                     "LEFT JOIN project ON client.id = project.client_id " +
                     "GROUP BY client.name " +
                     "HAVING COUNT(project.id) > ?";

        Connection conn = Database.getInstance().getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) { 
            
            pstmt.setInt(1, minProjects);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String name = rs.getString("name");
                    int projectCount = rs.getInt("project_count"); 
                    list.add(new MaxProjectCountClient(name, projectCount));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void main(String[] args) {
        DatabaseQueryService queryService = new DatabaseQueryService();
        
        System.out.println("--- Клієнти з максимальною кількістю проектів (Завдання 4) ---");
        List<MaxProjectCountClient> maxProjects = queryService.findMaxProjectsClient();
        maxProjects.forEach(System.out::println);

        System.out.println("\n--- Тест PreparedStatement (Завдання 6: проєкти > 1) ---");
        List<MaxProjectCountClient> filtered = queryService.findClientsWithProjectsGreaterThan(1);
        filtered.forEach(System.out::println);
    }
}