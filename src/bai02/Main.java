package bai02;

public class Main {
    public static void main(String[] args) {
        PasswordValidator validator = password -> password.length()>=8;

        String password1 = "12345678";
        String password2 = "12345";

        System.out.println("Password " + password1 + " is valid: " + validator.isValid(password1));
        System.out.println("Password " + password2 + " is valid: " + validator.isValid(password2));
    }
}
