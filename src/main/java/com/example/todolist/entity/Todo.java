package com.example.todolist.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "todos")
public class Todo {

    @Id
    @NotNull(message = "Id is required")
    private Integer id;

    @NotBlank(message = "Title is required")
    private String title;

    private Boolean completed = Boolean.FALSE;
}
