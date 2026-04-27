package com.restrausearch.restrausearch;

import org.springframework.beans.factory.annotation.Autowired;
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
        return userService.getAllTopics();
    }

    @PostMapping("/addUser")
    public void addTopic(@RequestBody UserModel topic) {
        userService.addTopic(topic);
    }

    @PutMapping("/update/user/{id}")
    public void updateTopic(@RequestBody UserModel topic, @PathVariable String id) {
        userService.updateTopic(id, topic);
    }

    @DeleteMapping("/delete/user/{id}")
    public void deleteTopic(@PathVariable String id) {
        userService.deleteTopic(id);
    }


}
