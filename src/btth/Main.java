package btth;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        UserManagement manager = new UserManagement();

        User user = manager.userSupplier.get();

        User tranKhanhAn = new User("ankhanh123", "ankhanh@gmail.com", "ADMIN", "ACTIVE");
        User phamLanNhi = new User("lannhi001", "lannhi@gmail.com", "USER", "ACTIVE");
        User tranHuuKhang = new User("huukhang02", "huukhang@gmail.com", "USER", "INACTIVE");
        User tranGiaBao = new User("giabao99", "giabao@gmail.com", "ADMIN", "ACTIVE");

        String username = tranKhanhAn.getUsername();
        boolean valid = IUserAccount.isStandardLength(username);

        System.out.println("Username hợp lệ: " + valid);

        String email = manager.getEmail.apply(tranKhanhAn);
        System.out.println("Email: " + email);

        List<User> users = new ArrayList<>();

        users.add(tranKhanhAn);
        users.add(phamLanNhi);
        users.add(tranHuuKhang);
        users.add(tranGiaBao);

        users.forEach(System.out::println);
    }
}
