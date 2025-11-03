package ra.com.service;

import ra.com.model.user;

import java.util.List;

public interface loginService {
    public user login(String username, String password);
    public List<user> getAllUsers();
}
