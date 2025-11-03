package ra.com.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.model.film;
import ra.com.repository.filmRepository;
import ra.com.service.filmService;

import java.util.List;

@Service
public class filmServiceImp implements filmService {
    @Autowired
    private filmRepository filmRepo;

    @Override
    public List<film> filmAll() {
        return filmRepo.getAllFilms();
    }

    @Override
    public film filmById(int id) {
        return filmRepo.findFilmById(id);
    }

    @Override
    public boolean update_film(film film) {
        return filmRepo.update_film(film);
    }

    @Override
    public boolean delete_film(int filmID){
        return filmRepo.delete_film(filmID);
    }

    @Override
    public boolean add_new_film(film film){
        return filmRepo.add_new_film(film);
    }

}
