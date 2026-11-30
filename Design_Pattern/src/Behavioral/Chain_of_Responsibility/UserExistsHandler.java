package Behavioral.Chain_of_Responsibility;

public class UserExistsHandler extends Handler {
    private Database database;

    public UserExistsHandler(Database database) {
        this.database = database;
    }

    @Override
    public boolean handle(String username, String password) {
        System.out.println(database.IsValidUser(username));
        if(!database.IsValidUser(username)){
            System.out.println("This User is not Registered");
            System.out.println("Sign Up to our App Now ");
            return false;
        }
        return handleNext(username, password);
    }
}
