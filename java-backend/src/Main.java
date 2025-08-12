import dao.UserAccountDao;
import model.UserAccount;
import repository.UserRepository;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main (String[] args) {
        UserRepository repo = new UserRepository();

        // Save to database
        repo.addUserAccount(new UserAccount(1, "john@example.com", "123456", "user", true, LocalDate.now(), LocalDate.now()));
        repo.addUserAccount(new UserAccount(2, "admin@example.com", "adminpass", "admin",true, LocalDate.now(), LocalDate.now()));

        // Fetch and display all users
        for (UserAccount account: repo.getAllUserAccount()){
            System.out.println(account);
        }
    }
}