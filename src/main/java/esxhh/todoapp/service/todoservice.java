package esxhh.todoapp.service;

import esxhh.todoapp.entity.todo;
import esxhh.todoapp.repository.todorepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class todoservice {

    private final todorepository repository;

    public todoservice(todorepository repository) {
        this.repository = repository;
    }

    public List<todo> getAllTodos() {
        return repository.findAll();
    }

    public todo createTodo(todo todo) {
        return repository.save(todo);
    }

    public todo updateTodo(Long id, todo updatedTodo) {
        todo todo = repository.findById(id).orElseThrow();

        todo.setTitle(updatedTodo.getTitle());
        todo.setCompleted(updatedTodo.isCompleted());

        return repository.save(todo);
    }

    public void deletetodo(Long id) {
        repository.deleteById(id);
    }
}