package bai06;

public class Main {
    public static void main(String[] args) {
        UserProcessor processor =UserUtils::convertToUpperCase;
        User user = new User("Tran Khanh An");
        System.out.println(processor.process(user));
    }
}
