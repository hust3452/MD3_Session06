package ra.com.repository.imp;

import com.mysql.cj.jdbc.CallableStatement;
import org.springframework.stereotype.Repository;
import ra.com.model.film;
import ra.com.repository.filmRepository;
import ra.com.util.ConnectionDB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class filmRepositoryImp implements filmRepository {
    @Override
    public List<film> getAllFilms() {
        Connection conn = null;
        CallableStatement callSt = null;
        List<film> listFilm = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt= (CallableStatement) conn.prepareCall("{call find_all_film()}");
            ResultSet rs = callSt.executeQuery();
            listFilm = new ArrayList<film>();
            while (rs.next()) {
                film film = new film();
                film.setFilmId(rs.getLong("filmId"));
                film.setTitle(rs.getString("title"));
                film.setDirector(rs.getString("director"));
                film.setGenre(rs.getString("genre"));
                film.setDescription(rs.getString("description"));
                film.setDuration(rs.getInt("duration"));
                film.setLanguage(rs.getString("language"));
                listFilm.add(film);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return listFilm;
    }

    @Override
    public film findFilmById(int filmId) {
        Connection conn = null;
        CallableStatement callSt = null;
        film film = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt= (CallableStatement) conn.prepareCall("{call find_film_by_id(?)}");
            callSt.setInt(1, filmId);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                film = new film();
                film.setFilmId(rs.getLong("filmId"));
                film.setTitle(rs.getString("title"));
                film.setDirector(rs.getString("director"));
                film.setGenre(rs.getString("genre"));
                film.setDescription(rs.getString("description"));
                film.setDuration(rs.getInt("duration"));
                film.setLanguage(rs.getString("language"));

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return film;
    }

    @Override
    public boolean update_film(film film) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt= (CallableStatement) conn.prepareCall("{call update_film(?,?,?,?,?,?,?)}");
            callSt.setLong(1,film.getFilmId());
            callSt.setString(2,film.getTitle());
            callSt.setString(3,film.getDirector());
            callSt.setString(4,film.getGenre());
            callSt.setString(5,film.getDescription());
            callSt.setInt(6,film.getDuration());
            callSt.setString(7,film.getLanguage());
            callSt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return false;
    }

    @Override
    public boolean delete_film(int filmID) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt= (CallableStatement) conn.prepareCall("{call delete_film(?)}");
            callSt.setLong(1,filmID);
            callSt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return false;
    }

    @Override
    public boolean add_new_film(film film) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt= (CallableStatement) conn.prepareCall("{call add_newfilm(?,?,?,?,?,?)}");
            callSt.setString(1,film.getTitle());
            callSt.setString(2,film.getDirector());
            callSt.setString(3,film.getGenre());
            callSt.setString(4,film.getDescription());
            callSt.setInt(5,film.getDuration());
            callSt.setString(6,film.getLanguage());
            callSt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn,callSt);
        }
        return false;
    }



}
