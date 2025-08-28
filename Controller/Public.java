package com.firstProject.myFirstProject.Controller;
import com.firstProject.myFirstProject.Entity.User;
import com.firstProject.myFirstProject.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class Public {

    @Autowired
    private UserService userService;

    @GetMapping("/public")
    public String health() {
        return "Health check passed!";
    }


    @PostMapping("/create-user")
    public ResponseEntity<User> createUser(@RequestBody User myUser){
        try {
            userService.createNewUser(myUser);
            return new ResponseEntity<>(myUser, HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}