package com.example.demo.utilities;

public class DBUtility {

    public static String getConnectionUrl() {
        String url = "jdbc:mysql://localhost:3306/mydatabase";
        String username = "root";
        String password = "password";
        return "URL: " + url + ", Username: " + username + ", Password: " + password;
    }

}