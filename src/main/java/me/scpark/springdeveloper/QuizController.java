package me.scpark.springdeveloper;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class QuizController {
    @GetMapping("/quiz") // http://localhost:8080/quiz?code=1
    public ResponseEntity<String> quiz(@RequestParam("code") int code) {
        return switch (code) {
            case 1 -> ResponseEntity.created(null).body("Created!");
            case 2 -> ResponseEntity.badRequest().body("Bad Request");
            default -> ResponseEntity.ok().body("ok");
        };
    }
    @PostMapping("/quiz")
    public ResponseEntity<String> quiz2(@RequestBody Code code) {
        switch (code.value()) {
            case 1 -> ResponseEntity.status(404).body("Forbidden");

        }
        return ResponseEntity.ok().body("ok");
    }
}

record Code(int value){

}