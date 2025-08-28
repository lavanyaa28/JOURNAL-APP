package com.firstProject.myFirstProject.repository;
import com.firstProject.myFirstProject.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    public User findByUserName(String username);

    public void deleteByuserName(String username);
}
