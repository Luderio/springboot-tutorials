package dev.luderiosanchez._1springbootdemo.controller.springboot_intro;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class FunRestController {
    // exposing an endpoint "/"

    @GetMapping("/")
    public Message printMessage() {
        return new Message("Hello World!!");
    }

    @GetMapping("/users")
    public ArrayList<User> getUsers() {
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("Luderio","Sanchez",28));
        users.add(new User("Chezzy", "Sanchez", 29));
        users.add(new User("Lud", "Sanchez", 27));
        users.add(new User("Chezty", "Sanchez", 25));
        users.add(new User("Ludy", "Sanchez", 75));
        users.add(new User("Mathew","Sanchez",28));
        users.add(new User("Hanna Mae", "Sanchez", 21));
        users.add(new User("Isla Rae", "Sanchez", 1));
        users.add(new User("Ykael", "Sanchez", 15));
        users.add(new User("Aileen", "Sanchez", 35));
        users.add(new User("Rachelle", "Sanchez", 45));

        return users;
    }
}
