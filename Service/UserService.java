package com.firstProject.myFirstProject.Service;
import com.firstProject.myFirstProject.Entity.User;
import com.firstProject.myFirstProject.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserService {

    @Autowired
    private UserRepository userRepository;
    private static PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();

    // get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // create a new user
    public boolean createNewUser(User myUser){
        try{
            myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));
            myUser.setRoles(Arrays.asList("User"));
            userRepository.save(myUser);
            return true;
        } catch (Exception e) {
            log.error("Exception",e);
            return false;
        }
    }

    public void saveUser(User myUser){
        try{
            userRepository.save(myUser);
        } catch (Exception e) {
            log.error("Exception",e);
        }
    }

    public void saveAdmin(User myUser){
        try{
            myUser.setPassword(passwordEncoder.encode(myUser.getPassword()));
            myUser.setRoles(Arrays.asList("ADMIN"));
            userRepository.save(myUser);
        } catch (Exception e) {
            log.error("Exception",e);
        }
    }

    // get a user by id
    public Optional<User> getUserById(ObjectId myId){
        return userRepository.findById(myId);
    }

    //delete a user by id
    public void deleteById(ObjectId myId){
        userRepository.deleteById(myId);
    }

    //delete a user by username
    public void deleteByUsername(String username){
        userRepository.deleteByuserName(username);
    }

    // get user by username
    public User findByUserName(String username)
    {
        return userRepository.findByUserName(username);
    }
}
