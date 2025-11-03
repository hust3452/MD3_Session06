package ra.com.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.model.user;
import ra.com.repository.loginRepository;
import ra.com.service.loginService;

import java.util.List;

@Service
public class loginServiceImp implements loginService {

    @Autowired
    private loginRepository loginRepo;

    @Override
    public user login(String username, String password) {
       return loginRepo.login(username, password);
    }

    @Override
    public List<user> getAllUsers() {
        return loginRepo.getAllUsers();
    }
}
