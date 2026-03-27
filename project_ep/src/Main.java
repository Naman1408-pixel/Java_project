public class Main {
    public static void main(String[] args) {

        boolean result = LoginService.login("test@gmail.com", "1234");

        if (result) {
            System.out.println("Login successful");
        } else {
            System.out.println("Invalid credentials");
        }
    }
}