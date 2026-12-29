package com.learncodewithdurgesh;


import com.learncodewithdurgesh.model.User;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("My First maven project");
        User ankit = new User("Ankit", 13);
        System.out.println(ankit);
    }
}
