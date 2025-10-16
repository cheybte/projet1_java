package com.example.todo.dao;

import com.example.todo.model.Task;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class TaskDao {
    private final JdbcTemplate jdbc;
    private final RowMapper<Task> mapper = (rs, i) ->
        new Task(rs.getInt("id"), rs.getString("title"), rs.getBoolean("done"));

    public TaskDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Task> findAll() {
        return jdbc.query("SELECT id,title,done FROM tasks ORDER BY id DESC", mapper);
    }

    public void insert(String title) {
        jdbc.update("INSERT INTO tasks(title,done) VALUES (?,0)", title);
    }

    public void toggle(int id) {
        jdbc.update("UPDATE tasks SET done = NOT done WHERE id=?", id);
    }

    public void delete(int id) {
        jdbc.update("DELETE FROM tasks WHERE id=?", id);
    }
}
