package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.com.model.film;
import ra.com.model.user;
import ra.com.service.filmService;
import ra.com.service.loginService;

import java.util.List;

@Controller
public class loginController {
    @Autowired
    private loginService loginService;
    private filmService fService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String login(String username, String password, RedirectAttributes redirectAttributes) {
        user result = loginService.login(username, password);
        if (result != null) {
            String roleCheck = String.valueOf(result.getRole());
            if (roleCheck.equals("ADMIN")) {
                return "redirect:/admin";
            } else if (roleCheck.equals("USER")) {
                return "redirect:/home";
            }
        }
        return "error";
    }

    @GetMapping("/admin")
    public String admin(Model model) {
        List<user> users = loginService.getAllUsers();
        model.addAttribute("users", users);
        return "admin";
    }
//    @GetMapping("/home")
//    public String home(Model model) {
//        return "home";
//    }

}

