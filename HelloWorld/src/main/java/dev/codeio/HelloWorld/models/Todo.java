package dev.codeio.HelloWorld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue
    Long id;
    @NotNull
    @NotBlank
    String title;
    @NotNull
    @NotBlank
//    @Size(min = 1, max = 100)
//    @Pattern(regexp = "^[0-9]{10}$")
//    @Min(0)
//    @Max(100)
    String description;
    Boolean isCompleted;
//    @Email
//    String email;
}
