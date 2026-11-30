package Behavioral.Chain_of_Responsibility;

import java.util.HashMap;
import java.util.Map;

public class Database {
    private final Map <String,String> users;

    public Database() {
        users = new HashMap<>();
        users.put("admin_username", "admin_password");
        users.put("user_username", "user_password");
    }

    public boolean IsValidUser(String username){
        System.out.println("IsValidUser "+users.containsKey(username));
        return users.containsKey(username);
    }

    public boolean IsValidPassword(String username ,String password){
        String stored = users.get(username);
        return stored != null && stored.equals(password);
    }
}
