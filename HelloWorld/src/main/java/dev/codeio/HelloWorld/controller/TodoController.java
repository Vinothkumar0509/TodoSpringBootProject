package dev.codeio.HelloWorld.controller;

import dev.codeio.HelloWorld.service.TodoService;
import dev.codeio.HelloWorld.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
/*Dont need to give /api/v1/todo for all methods in controller methods*/
@RequestMapping("/api/v1/todo")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @GetMapping("/get")
    String getTodo() {
        return "Todo";
    }

//    @GetMapping("/get")
//    String getTodo()
//    {
//        return "Hi Todos";
//    }

    //PathVariable
    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable long id) {
        try {
            Todo createdtodo = todoService.getTodoById(id);
            return new ResponseEntity<>(createdtodo, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    ResponseEntity<List<Todo>> getTodos() {
        return new ResponseEntity<List<Todo>>(todoService.getTodos(), HttpStatus.OK);
    }

//    //RequestParam (?id key = value34)
//    @GetMapping
//    String getTodoByIdParam(@RequestParam("todoId") long id) {
//        return "Todos with Id " + id;
//    }

    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodosByPaged(@RequestParam int page, @RequestParam int size) {
        return new ResponseEntity<>(todoService.getAllTodosPage(page, size), HttpStatus.OK);
    }

    @PostMapping("/create")
    ResponseEntity<Todo> createUser(@RequestBody Todo todo) {
        Todo createdtodo = todoService.createTodo(todo);
        return new ResponseEntity<>(createdtodo, HttpStatus.CREATED);
    }

    @PutMapping
    ResponseEntity<Todo> updateTodoById(@RequestBody Todo todo) {
        return new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    void deleteUser(@PathVariable long id) {
        todoService.deleteTodoById(id);
    }
}
