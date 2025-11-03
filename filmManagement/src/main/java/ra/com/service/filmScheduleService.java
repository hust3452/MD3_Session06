package ra.com.service;

import ra.com.model.Schedual;

import java.util.List;

public interface filmScheduleService {
    public List<Schedual> findAllFilmShedule();

    Schedual findFilmSheduleById(long id);

    boolean update_schedule(Schedual schedual);
}
