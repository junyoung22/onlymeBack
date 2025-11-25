package com.onlyme.project.OnlyMeProject.service;

import com.onlyme.project.OnlyMeProject.dto.SignupRequest;
import com.onlyme.project.OnlyMeProject.dto.SignupResponse;
import com.onlyme.project.OnlyMeProject.entity.User;
import com.onlyme.project.OnlyMeProject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SignupResponse signup(SignupRequest request){
        // 1. [유효성 검사] 이미 존재하는 로그인 ID인지 확인
        if (userRepository.existsByUserLoginId(request.getUserLoginId())) {
            throw new IllegalArgumentException("이미 사용 중인 ID입니다.");
        }

        // 2. [보안 강화] 비밀번호 해싱 (필수!)
        String encodedPassword = passwordEncoder.encode(request.getUserPassword());

        // 3. DTO -> Entity 변환
        User newUser = User.builder()
                .userLoginId(request.getUserLoginId())
                .userPassword(encodedPassword) // 해싱된 비밀번호 저장
                .userNickname(request.getUserNickname())
                .userTel(request.getUserTel())
                .userLoginProvider("LOCAL") // 일반 회원가입이므로 "LOCAL"로 설정
                .build();

        // 4. Repository 호출 및 저장
        // DB에 저장되면서 newUser 객체에 PK(userId)가 채워짐
        User savedUser = userRepository.save(newUser);

        // 5. Entity -> Response DTO 변환 및 반환
        return SignupResponse.builder()
                .userId(savedUser.getUserId()) // DB가 부여한 ID 반환
                .userLoginId(savedUser.getUserLoginId())
                .userNickname(savedUser.getUserNickname())
                .userTel(savedUser.getUserTel())
                .userLoginProvider(savedUser.getUserLoginProvider())
                .build();
    }

}
