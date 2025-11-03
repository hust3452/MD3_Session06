package ra.com.repository;

import ra.com.model.film;

import java.util.List;

public interface filmRepository {
    List<film> getAllFilms();

    film findFilmById(int filmId);

    boolean update_film(film film);

    boolean delete_film(int filmID);

    boolean add_new_film(film film);
}
