package Behavioral.Chain_of_Responsibility;

public class Executor {
    public static void main(String[] args) {
        Database database = new Database();
        Handler handler = new UserExistsHandler(database)
                .setNextHandler(new ValidPasswordHandler(database));
        AuthService service = new AuthService(handler);
        service.login("user_username", "user_password");
    }
}
