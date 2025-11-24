package kr.java.join.model.mapper;

import kr.java.join.model.dto.UserLoginDTO;
import kr.java.join.model.dto.UserLoginWIthInfoDTO;

public interface UserLoginMapper {
    UserLoginDTO findByUsername(String username);
    UserLoginWIthInfoDTO findByUsernameWithInfo(String username); // Join할려고 이렇게함.
}
