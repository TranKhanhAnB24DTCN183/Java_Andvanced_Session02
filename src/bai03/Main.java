package bai03;

public class Main {
    public static void main(String[] args) {
        User user = new User("Tran Khanh An", "password123");
        System.out.println("Username: " + user.getUsername());
        System.out.println("Password: " + user.getPassword());
        System.out.println("Authenticated: " + user.isAuthenticated());

        String encryptedPassword = Authenticatable.encrypt(user.getPassword());
        System.out.println("Encrypted Password: " + encryptedPassword);
    }
}
