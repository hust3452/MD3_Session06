package ra.com.model;
import lombok.*;

import ra.com.model.constant.Role;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class user {
private long id;
private String username;
private String password;
private String phone;
private String address;
private String gender;
private String email;
private Role role;

}