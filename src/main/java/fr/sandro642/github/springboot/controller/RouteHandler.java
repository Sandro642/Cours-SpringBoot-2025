package fr.sandro642.github.springboot.controller;

import fr.sandro642.github.springboot.crud.User;
import fr.sandro642.github.springboot.routes.v1.Hello;
import fr.sandro642.github.springboot.routes.v1.Greet;
import fr.sandro642.github.springboot.routes.v2.Hellov2;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RouteHandler {
    @GetMapping("/hello")
    public Hello hello() {
        final String template = "Hello World";
        return new Hello(template);
    }

    @GetMapping("/hellov2/{name}")
    public Hellov2 hellov2(@PathVariable String name) {
        final String template = "Hello %s!";
        return new Hellov2(String.format(template, name));
    }

    @GetMapping("/greet")
    public Greet greet(@RequestParam(defaultValue = "Guest") String name) {
        final String template = "Hello %s!";
        return new Greet(String.format(template, name));
    }


    /// Crud User

    @GetMapping("/users")
    public List<User> getUser() {
        return User.getUsers();
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User request) {
        final long id = java.util.concurrent.ThreadLocalRandom.current().nextLong(1, 1000);
        return User.createUser(request.setId(id), request.getName(), request.getEmail());
    }

    @GetMapping("/users/{id}")
    public List<User> getUserFromId(@PathVariable long id) {
        return User.getUser(id);
    }

    @PutMapping("/users/{id}")
    public List<User> putInfoInUser(@PathVariable long id, @RequestBody User updatedUser) {
        return User.newInfoUser(id, updatedUser.getName(), updatedUser.getEmail());
    }

    @DeleteMapping("/users/{id}")
    public Object deleteUserFromId(@PathVariable long id) {
        User.deleteUser(id);
        return "Users has been deleted ! " + id;
    }
}
