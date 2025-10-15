package io.github.grano22.observability_as_code;

import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class MainController {
    public record SimpleIndexResponse(@NonNull String message) {}

    @GetMapping("/")
    public SimpleIndexResponse index() {
        return new SimpleIndexResponse("Welcome to the CPU stress application");
    }
}
