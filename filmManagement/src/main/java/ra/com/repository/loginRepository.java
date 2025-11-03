package ra.com.repository;

import ra.com.model.user;

import java.util.List;

public interface loginRepository {
    user login(String username, String password);
    List<user> getAllUsers();
}
