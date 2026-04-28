package com.restrausearch.restrausearch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {


//    get,post,put,delete
//    @PutMapping() // update
//    {
//        email
//        id
//        email
//        pswd
//        phone num
//        name
//    }

    @GetMapping("/about")
    public static String solve() {
        return "Hello world";
    }

    @Autowired
    private UserService userService;

//            [Model]
//    Controller -> Service -> Repository
    @GetMapping("/getAllUsers")
    public List<UserModel> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/addUser")
    public void addTopic(@RequestBody UserModel topic) {
        userService.addUser(topic);
    }

    @PutMapping("/update/user/{id}")
    public void updateTopic(@RequestBody UserModel topic, @PathVariable String id) {
        userService.updateUser(id, topic);
    }

    @DeleteMapping("/delete/user/{id}")
    public void deleteTopic(@PathVariable String id) {
        userService.deleteUser(id);
    }


}
