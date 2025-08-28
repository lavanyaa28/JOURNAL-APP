package com.firstProject.myFirstProject.Controller;
import com.firstProject.myFirstProject.Entity.User;
import com.firstProject.myFirstProject.Service.JournalEntryService;
import com.firstProject.myFirstProject.Service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping("")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> allUsers = userService.getAllUsers();
        return new ResponseEntity<>(allUsers,HttpStatus.OK);
    }

    @PutMapping("/update")
    public ResponseEntity<User> updateById(@RequestBody User myUser) {
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String username=auth.getName();
        User user1 = userService.findByUserName(username);
        user1.setUserName(myUser.getUserName());
        user1.setPassword(myUser.getPassword());
        userService.createNewUser(user1);
        return new ResponseEntity<>(user1,HttpStatus.OK);
    }

    @GetMapping("/get/{myId}")
    public ResponseEntity<User> getUserById(@PathVariable ObjectId myId){
        Optional<User> user1 = userService.getUserById(myId);
        if(user1.isPresent())
        {
            return new ResponseEntity<>(user1.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<User> deleteById(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username= auth.getName();
        userService.deleteByUsername(username);

//        List<JournalEntry> journalEntry = userService.findByUserName(username).getJournalEntries();
//        for (JournalEntry entry : journalEntry) {
//            journalEntryService.deleteById(entry.getId());
//        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
