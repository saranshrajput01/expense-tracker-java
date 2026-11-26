import java.util.HashMap;

public class UserManager {
    private static HashMap<String, String> users = new HashMap<>();

    static {
        users.put("admin", "123");
    }

    public static boolean login(String u, String p) {
        return users.containsKey(u) && users.get(u).equals(p);
    }
}