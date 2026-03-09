package btth;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class UserManagement {
    Supplier<User> userSupplier = User::new;

    Predicate<User> isActive = user -> user.getStatus().equals("ACTIVE");

    Function<User, String> getEmail = User::getEmail;
}
