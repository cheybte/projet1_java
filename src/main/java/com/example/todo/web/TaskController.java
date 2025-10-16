package com.example.todo.web;

import com.example.todo.dao.TaskDao;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private final TaskDao dao;

    public TaskController(TaskDao dao) {
        this.dao = dao;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("tasks", dao.findAll());
        return "list"; // /WEB-INF/jsp/list.jsp
    }

    @PostMapping("/add")
    public String add(@RequestParam String title) {
        dao.insert(title);
        return "redirect:/tasks";
    }

    @PostMapping("/toggle")
    public String toggle(@RequestParam int id) {
        dao.toggle(id);
        return "redirect:/tasks";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam int id) {
        dao.delete(id);
        return "redirect:/tasks";
    }
}
