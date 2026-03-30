package dev.codeio.HelloWorld.repository;

//Used to communicate btwn database and java

import dev.codeio.HelloWorld.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {


}
