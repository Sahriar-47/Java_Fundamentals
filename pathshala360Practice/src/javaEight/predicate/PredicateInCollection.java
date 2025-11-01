package javaEight.predicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

class User {
    String name, role;
    User() {};
    User(String name, String role) {
        this.name = name;
        this.role = role;
    }
    String getName() { return name; }
    String getRole() { return role; }
    public String toString() {
        return "UserName : "+name + "," + "roleName :" +role;
    }

    public static List<User> process (List<User> users, Predicate<User> predicate) {
        List<User> result = new ArrayList<>();
        for(User u: users) {
            if(predicate.test(u))
                result.add(u);
        }
        return result;
    }
}

public class PredicateInCollection {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User("John", "Admin"));
        users.add(new User("Sahriar", "Manager"));

        User obj = new User();
        List<User> admins = obj.process(users, (User u) -> u.getRole().equals("Admin"));

        System.out.println(admins);
    }
}

