package com.onlyme.project.OnlyMeProject.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SignupResponse {
    private Long userId;
    private String userLoginId;
    private String userNickname;
    private String userTel;
    private String userLoginProvider;
    private String userImageUrl;
}
