package com.onlyme.project.OnlyMeProject.repository;

import com.onlyme.project.OnlyMeProject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // 1. [유효성 검사] 로그인 ID 존재 여부 확인용 메서드
    boolean existsByUserLoginId(String userLoginId);
}
