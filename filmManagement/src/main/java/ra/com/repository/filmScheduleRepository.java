package ra.com.repository;

import ra.com.model.Schedual;

import java.util.List;

public interface filmScheduleRepository {
    List<Schedual> findAllFilmShedule();

    Schedual findFilmSheduleById(long id);

    boolean update_schedule(Schedual schedual);
}
