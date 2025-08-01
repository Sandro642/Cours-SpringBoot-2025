package fr.sandro642.github.springboot.crud;

import java.util.ArrayList;
import java.util.List;

public class User {

    private Long id;
    private String name;
    private String email;

    public static List<User> userData = new ArrayList<>();

    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public static User createUser(Long id, String name, String email) {
        User newUser = new User(id, name, email);
        userData.add(newUser);
        return newUser;
    }

    public static List<User> getUsers() {
        return userData;
    }

    public static List<User> getUser(long id) {
        List<User> result = new ArrayList<>();
        for (User user : userData) {
            if (user.getId() == id) {
                result.add(user);
            }
        }
        return result;
    }

    public static List<User> newInfoUser(long id, String newName, String newEmail) {
        List<User> result = new ArrayList<>();
        for (User user : userData) {
            if (user.getId() == id) {
                user.setName(newName);
                user.setEmail(newEmail);
                result.add(user);
            }
        }
        return result;
    }

    public static List<User> deleteUser(long id) {
        List<User> deletedUsers = new ArrayList<>();
        userData.removeIf(user -> {
            if (user.getId() == id) {
                deletedUsers.add(user);
                return true;
            }
            return false;
        });
        return deletedUsers;
    }

    // Getters et setters si besoin


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public long setId(long Id) { this.id = Id;
        return Id;
    }
    public long getId() { return id; }
}