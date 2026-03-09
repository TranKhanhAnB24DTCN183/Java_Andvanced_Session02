package bai01;
class User {
    private String username;
    private String role;

    public User() {
        this.username = "defaultUser";
        this.role = "USER";
    }

    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "User{username='" + username + "', role='" + role + "'}";
    }
}
