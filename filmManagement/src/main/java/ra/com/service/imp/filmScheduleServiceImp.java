package ra.com.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.model.Schedual;
import ra.com.repository.filmScheduleRepository;
import ra.com.service.filmScheduleService;

import java.util.List;

@Service
public class filmScheduleServiceImp implements filmScheduleService {
    @Autowired
    private filmScheduleRepository filmScheduleRepository;

    @Override
    public List<Schedual> findAllFilmShedule(){
        return filmScheduleRepository.findAllFilmShedule();
    }
    @Override
    public Schedual findFilmSheduleById(long id){
        return filmScheduleRepository.findFilmSheduleById(id);
    }
    @Override
    public boolean update_schedule(Schedual schedual){
        return filmScheduleRepository.update_schedule(schedual);
    }


}
