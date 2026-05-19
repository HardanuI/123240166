/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pbo.latres.infrastructure;

import com.pbo.latres.dto.InsertTodoDTO;
import com.pbo.latres.model.TodoRepository;
import com.pbo.latres.model.TodoTask;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Lenovo
 */
public class MySQLTodoRepository implements TodoRepository {

    private final Connection connection;

    public MySQLTodoRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<TodoTask> getAll() {
        List<TodoTask> result = new ArrayList<>();
        String sql = "SELECT id, title, status FROM todos ORDER BY id";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(new TodoTask(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch all todos", e);
        }
        return result;
    }

    @Override
    public TodoTask getById(int id) {
        String sql = "SELECT id, title, status FROM todos WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new TodoTask(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to fetch todo by id: " + id, e);
        }
        return null;
    }

    @Override
    public Boolean insert(InsertTodoDTO dto) {
        String sql = "INSERT INTO todos (title, status) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, dto.getTitle());
            ps.setString(2, dto.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert todo", e);
        }
    }

    @Override
    public Boolean update(TodoTask task) {
        String sql = "UPDATE todos SET title = ?, status = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, task.getTitle());
            ps.setString(2, task.getStatus());
            ps.setInt(3, task.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update todo id: " + task.getId(), e);
        }
    }

    @Override
    public Boolean deleteById(int id) {
        String sql = "DELETE FROM todos WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete todo id: " + id, e);
        }
    }
}