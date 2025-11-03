package ra.com.repository.imp;

import com.mysql.cj.jdbc.CallableStatement;
import org.springframework.stereotype.Repository;
import ra.com.model.Schedual;
import ra.com.repository.filmScheduleRepository;
import ra.com.util.ConnectionDB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class filmScheduleRepositoryImp implements filmScheduleRepository {
    @Override
    public List<Schedual> findAllFilmShedule() {
        Connection conn = null;
        CallableStatement callSt = null;
        List<Schedual> schedualsList   = null;
        try{
        conn = ConnectionDB.openConnection();
        callSt = (CallableStatement) conn.prepareCall("{call find_all_schedules()}");
        ResultSet rs = callSt.executeQuery();
        schedualsList = new ArrayList<Schedual>();

        while(rs.next()){
            Schedual schedual = new Schedual();
            schedual.setId(rs.getLong("id"));
            schedual.setMovieTitle(rs.getString("movie_title"));
            schedual.setShowTime(rs.getTimestamp("show_time").toLocalDateTime());
            schedual.setScreenRoomId(rs.getLong("screen_room_id"));
            schedual.setAvalableSeats(rs.getInt("available_seats"));
            schedual.setFormat(rs.getString("format"));
            schedualsList.add(schedual);
        }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return schedualsList;
    }

    @Override
    public Schedual findFilmSheduleById(long id) {
        Connection conn = null;
        CallableStatement callSt = null;
        Schedual schedual = null;
        try{
            conn = ConnectionDB.openConnection();
            callSt = (CallableStatement) conn.prepareCall("{call find_schedules_by_id(?)}");
            callSt.setLong(1, id);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()){
                schedual = new Schedual();
                schedual.setId(rs.getLong("id"));
                schedual.setMovieTitle(rs.getString("movie_title"));
                schedual.setShowTime(rs.getTimestamp("show_time").toLocalDateTime());
                schedual.setScreenRoomId(rs.getLong("screen_room_id"));
                schedual.setAvalableSeats(rs.getInt("available_seats"));
                schedual.setFormat(rs.getString("format"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn, callSt);
        }
        return schedual;
    }

    @Override
    public boolean update_schedule(Schedual schedual){
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt= (CallableStatement) conn.prepareCall("{call update_schedules(?,?,?,?,?,?)}");
            callSt.setLong(1,schedual.getId());
            callSt.setString(2,schedual.getMovieTitle());
            callSt.setString(3, String.valueOf(schedual.getShowTime()));
            callSt.setLong(4,schedual.getScreenRoomId());
            callSt.setInt(5, (int) schedual.getScreenRoomId());
            callSt.setString(6,schedual.getFormat());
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
