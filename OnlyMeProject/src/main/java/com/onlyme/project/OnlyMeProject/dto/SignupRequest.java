package com.onlyme.project.OnlyMeProject.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SignupRequest {
    private String userLoginId;
    private String userPassword;
    private String userNickname;
    private String userTel;
}
