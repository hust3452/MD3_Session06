package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ra.com.model.film;
import ra.com.service.filmService;

import java.util.List;

@Controller
public class filmController {
    @Autowired
    private filmService filmservice;

    @GetMapping("/home")
    public String film(Model model) {
        List<film> filmList=filmservice.filmAll();
        model.addAttribute("filmList", filmList);
        return "home";
    }


    @GetMapping("/initUpdate")
    public String initUpdate(Model model,int filmId) {
        film film = filmservice.filmById(filmId);
        model.addAttribute("film", film);
        return "updateFilm";
    }

    @PostMapping("/update")
    public String updateFilm(@ModelAttribute("film") film film) {
    boolean result = filmservice.update_film(film);
    if(result) {
        return "redirect:/home";
    }else {
        return "error";
    }
    }

    @GetMapping("/initAddFilm")
    public String addNewFilm() {
        return "addNewFilm";
    }

    @PostMapping("/addnewfilm")
    public String addNewFilm(@ModelAttribute("film") film film) {
        boolean result = filmservice.add_new_film(film);
        if(result) {
            return "redirect:/home";
        }else {
            return "error";
        }
    }
}
