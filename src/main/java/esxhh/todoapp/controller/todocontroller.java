package esxhh.todoapp.controller;

import esxhh.todoapp.entity.todo;
import esxhh.todoapp.service.todoservice;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/todos")
public class todocontroller {

    private final todoservice service;

    public todocontroller(todoservice service) {
        this.service = service;
    }

    @GetMapping
    public List<todo> gettodos() {
        return service.getAllTodos();
    }

    @PostMapping
    public todo createTodo(@RequestBody todo todo) {
        return service.createTodo(todo);
    }

    @PutMapping("/{id}")
    public todo updateTodo(@PathVariable Long id,
                           @RequestBody todo todo) {
        return service.updateTodo(id, todo);
    }

    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id) {
        service.deletetodo(id);
    }
}