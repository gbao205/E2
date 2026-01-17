package interfaces;
import models.User;
import java.util.List;

public interface IGymRepository {
    List<User> loadUsers();
    void saveUsers(List<User> users);
}