package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import ra.com.model.Schedual;
import ra.com.service.filmScheduleService;
import ra.com.service.filmService;

import java.util.List;

@Controller
public class filmSchedule {
    @Autowired
    private filmScheduleService filmSchedule;

    @GetMapping("/scheduleList")
    public String scheduleList(Model model) {
        List<Schedual> schedualList = filmSchedule.findAllFilmShedule();
        model.addAttribute("schedualList", schedualList);
        return "filmSchedule";
    }

    @GetMapping("/schedules/edit/{id}")
    public String schedulesEdit(@PathVariable long id,Model model) {
        Schedual schedual = filmSchedule.findFilmSheduleById(id);
        model.addAttribute("schedual", schedual);
        return "schedulesEdit";
    }

    @PostMapping("/schedulesEdit")
    public String scheduleUpdate(@ModelAttribute("schedual") Schedual schedual) {
        boolean result = filmSchedule.update_schedule(schedual);
        if(result) {
            return "redirect:/filmSchedule";
        }else {
            return "error";
        }
    }

}
