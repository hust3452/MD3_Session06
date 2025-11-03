package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import ra.com.model.film;
import ra.com.service.filmService;

import java.util.List;

@Controller
public class filmListController {
    @Autowired
    private filmService filmservice;

    @GetMapping("/initfilmList")
    public String filmList(Model model) {
        List<film> films = filmservice.filmAll();
        model.addAttribute("films", films);
        return "filmList";
    }

    @GetMapping("/filmDetail")
    public String filmDetail(int filmId, Model model) {
        film film = filmservice.filmById(filmId);
        model.addAttribute("film", film);
        return "filmDetail";
    }
}
