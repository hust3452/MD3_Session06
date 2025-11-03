package ra.com.repository.imp;

import com.mysql.cj.jdbc.CallableStatement;
import org.springframework.stereotype.Repository;
import ra.com.model.constant.Role;
import ra.com.model.user;
import ra.com.repository.loginRepository;
import ra.com.util.ConnectionDB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class loginRepositoryImp implements loginRepository {
    @Override
    public user login(String username, String password) {
        try {
            Connection conn = null;
            CallableStatement callSt = null;
            conn = ConnectionDB.openConnection();
            callSt = (CallableStatement) conn.prepareCall("{call login(?,?)}");
            callSt.setString(1, username);
            callSt.setString(2, password);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                user user = new user();
                user.setId(rs.getLong("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                user.setGender(rs.getString("gender"));
                user.setEmail(rs.getString("email"));
                user.setRole(Role.valueOf(rs.getString("role")));
                return user;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<user> getAllUsers() {

            Connection conn = null;
            CallableStatement callSt = null;
            List<user> listUser = null;
       try {
           conn = ConnectionDB.openConnection();
           callSt= (CallableStatement) conn.prepareCall("{call find_all_user()}");
           ResultSet rs = callSt.executeQuery();
           listUser = new ArrayList<user>();
           while (rs.next()) {
               user user = new user();
               user.setId(rs.getLong("id"));
               user.setUsername(rs.getString("username"));
               user.setPhone(rs.getString("phone"));
               user.setAddress(rs.getString("address"));
               user.setGender(rs.getString("gender"));
               user.setEmail(rs.getString("email"));
               user.setRole(Role.valueOf(rs.getString("role")));
               listUser.add(user);
           }
       } catch (SQLException e) {
           throw new RuntimeException(e);
       }finally {
           ConnectionDB.closeConnection(conn,callSt);
       }
       return listUser;
    }

}
