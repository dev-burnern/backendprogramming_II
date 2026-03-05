package me.scpark.springdeveloper;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloWorldController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello, World!";
    }

//    // http://localhost:8080/student?firstName=John&lastName=Doe
//    @GetMapping("/student")
//    public Student getStudent(@RequestParam("firstName") String firstName, @RequestParam("lastName") String lastName) {
//        return new Student(firstName, lastName);
//    }

    // http://localhost:8080/student/Chanho/Park
    @GetMapping("/student/{firstName}/{lastName}")
    public Student getStudent(
            @PathVariable("firstName") String firstName,
            @PathVariable("lastName") String lastName
    ) {
        return new Student(firstName, lastName);
    }
}
