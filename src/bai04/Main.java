package bai04;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Function<User,String> getUsername = User::getUsername;
        Consumer<User> printUsername = System.out::println;
        Supplier<User> createUser = User::new;

        User user = createUser.get();
        user.setUsername("TranKhanhAn");
        String username = getUsername.apply(user);
        System.out.println("Username: " + username);
        printUsername.accept(user);
    }
}
