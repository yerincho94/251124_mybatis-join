package kr.java.join.model.dto;

//public record UserLoginWIthInfoDTO(String username,
////                                   String password // 민감한 정보는 안넣는게 좋음
//                                   UserInfoDTO userInfoDTO) {
//}

public class UserLoginWIthInfoDTO {
    private String username;
    private UserInfoDTO userInfo;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public UserInfoDTO getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(UserInfoDTO userInfo) {
        this.userInfo = userInfo;
    }
}