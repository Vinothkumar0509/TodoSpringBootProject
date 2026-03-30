package dev.codeio.HelloWorld.service;

import dev.codeio.HelloWorld.models.Todo;
import dev.codeio.HelloWorld.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

//Ioc - giving the control or you know something
// where it create and manage all the obj that are used in the program
@Service
public class TodoService {
    //  //Plain Java
//    private TodoRepository todoRepository;
//
//    public TodoService() {
//       todoRepository = new TodoRepository();
//    }
//
//    public void printTodo() {
//        System.out.println(todoRepository.getAllTodos());
//   }
    @Autowired
    private TodoRepository todoRepository;

    public Todo createTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    public Todo updateTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    public void deleteTodoById(Long id) {
        todoRepository.delete(getTodoById(id));
    }

    public Page<Todo> getAllTodosPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return todoRepository.findAll(pageable);
    }

    public void deleteTodoById(Todo todo) {
        todoRepository.delete(todo);
    }


    public Todo getTodoById(Long id) {
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));

    }

    public List<Todo> getTodos() {
        return todoRepository.findAll();
    }
}
//bean -obj which is created and managed by spring
//@autowired is compulsory and it parent must be a bean