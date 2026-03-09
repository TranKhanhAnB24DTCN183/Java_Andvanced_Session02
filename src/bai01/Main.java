package bai01;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Predicate<User> isAdmin = u -> u.getRole().equals("ADMIN");

        Function<User, String> getUsername = User::getUsername;

        Consumer<User> printUserInfo = System.out::println;

        Supplier<User> createUser = User::new;

        User user1 = new User("tranKhanhAn", "ADMIN");
        User user2 = new User("phamLanNhi", "USER");

        System.out.println("Is Admin : " + isAdmin.test(user1));
        System.out.println("Username: " + getUsername.apply(user1));
        printUserInfo.accept(user1);

        System.out.println("Is Admin : " + isAdmin.test(user2));
        System.out.println("Username: " + getUsername.apply(user2));
        printUserInfo.accept(user2);

        User newUser = createUser.get();
        System.out.println("New User: " + newUser);
    }
}
