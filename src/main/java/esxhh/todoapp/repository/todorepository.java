package esxhh.todoapp.repository;

import esxhh.todoapp.entity.todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface todorepository extends JpaRepository<todo, Long> {
}
