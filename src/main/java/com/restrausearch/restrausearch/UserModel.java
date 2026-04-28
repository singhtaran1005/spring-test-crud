package com.restrausearch.restrausearch;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserModel {

        @Id
        private String id;
        @Column(name = "user_name")
        private String user;
        private String email;
        private Long phone;


}
