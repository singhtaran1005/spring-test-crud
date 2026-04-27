package com.restrausearch.restrausearch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class UserService {

//    @Autowired
//    private UserRepository userRepository;

    private List<UserModel> users = new ArrayList<>(Arrays.asList(
            new UserModel("abcd123", "taran", "taran@gmail.com", 2484252L),
            new UserModel("abcd124", "aman", "aman@gmail.com", 24653626232L)
    ));

    public List<UserModel> getAllTopics() {

        return users;
    }

    public void addTopic(UserModel topic) {
        users.add(topic);
    }

    public void updateTopic(String id, UserModel topic) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                users.set(i, topic);
                return;
            }
        }
    }

    public void deleteTopic(String id) {
        users.removeIf(t -> t.getId().equalsIgnoreCase(id));
    }
}
