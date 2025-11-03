package ra.com.service;

import ra.com.model.film;

import java.util.List;

public interface filmService {
    public List<film> filmAll();
    public film filmById(int id);

    boolean update_film(film film);

    boolean delete_film(int filmID);

    boolean add_new_film(film film);
}
