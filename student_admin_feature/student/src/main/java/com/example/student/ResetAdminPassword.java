
package com.example.student;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class ResetAdminPassword {

    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "Admin@123";

        String encryptedPassword = encoder.encode(password);

        System.out.println(encryptedPassword);
    }
}
