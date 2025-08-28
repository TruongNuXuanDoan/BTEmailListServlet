package murach.data;

import java.util.ArrayList;
import java.util.List;
import murach.business.User;

public class UserDB {
    private List<User> users = new ArrayList<>();

    public void insert(User user) {  // Không cần static
        if (user != null) {
            users.add(user);
        }
    }
}
