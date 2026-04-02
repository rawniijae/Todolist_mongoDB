package com.example.todolist.service;

import com.example.todolist.entity.Todo;
import com.example.todolist.exception.BadRequestException;
import com.example.todolist.exception.ResourceNotFoundException;
import com.example.todolist.repository.TodoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public Todo createTodo(Todo todo) {
        if (todo.getCompleted() == null) {
            todo.setCompleted(Boolean.FALSE);
        }
        return todoRepository.save(todo);
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public Todo getById(Integer id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
    }

    public Todo updateTodo(Integer id, Todo todo) {
        if (!id.equals(todo.getId())) {
            throw new BadRequestException("Path id and request body id must match");
        }
        Todo existingTodo = getById(id);
        existingTodo.setTitle(todo.getTitle());
        existingTodo.setCompleted(todo.getCompleted() != null ? todo.getCompleted() : existingTodo.getCompleted());
        return todoRepository.save(existingTodo);
    }

    public void deleteTodo(Integer id) {
        Todo existingTodo = getById(id);
        todoRepository.delete(existingTodo);
    }
}
