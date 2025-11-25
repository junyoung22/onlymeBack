package com.onlyme.project.OnlyMeProject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq_gen")
    @SequenceGenerator(
            name = "user_seq_gen",
            sequenceName = "USER_SEQ",
            allocationSize = 1  // 1씩 증가
    )
    @Column(name = "user_id")
    private Long userId;
    // 일반 아이디
    @Column(name = "user_login_id", unique = true)
    private String userLoginId;

    @Column(name = "user_password", nullable = false)
    private String userPassword;

    @Column(name = "user_nickname", nullable = false, unique = true)
    private String userNickname;

    @Column(name = "user_tel", nullable = false, unique = true)
    private String userTel;

    @Column(name = "user_kakao_id", unique = true)
    private Long userKakaoId;

    @Column(name = "user_image_url")
    private String userImageUrl;

    @Column(name = "user_status", nullable = false)
    private String userStatus; // (*'ACTIVE', 'DISABLED')
    // 신뢰자 여부
    @Column(name = "user_trust_status", nullable = false)
    private String userTrustStatus; // ('TRUST', *'GENERAL')
    // 천사뱃지 여부
    @Column(name = "user_angel_status", nullable = false)
    private String userAngelStatus; // ('ANGEL', *'GENERAL')
    // 권한
    @Column(name = "user_role", nullable = false)
    private String userRole; // (*'USER', 'ADMIN')
    // 로그인 상태
    @Column(name = "user_login_provider", nullable = false)
    private String userLoginProvider; // 기본값 없음 ('LOCAL', 'KAKAO')
    // 보유 포인트
    @Column(name = "user_point", nullable = false)
    private Integer userPoint; // *0
    // 누적 기부금(랭킹 조회 편리함)
    @Column(name = "user_total_donate", nullable = false)
    private Long userTotalDonate; // *0L

    @Column(name = "refresh_token")
    private String refreshToken;

    @Column(name = "user_create_at", nullable = false)
    private LocalDateTime userCreatedAt; // *now

    // 양방향 매핑 예시 (필요시)
//    @OneToMany(mappedBy = "user")
//    private List<Project> projects;
//
//    @OneToMany(mappedBy = "user")
//    private List<Comment> comments;
//
//    @OneToMany(mappedBy = "user")
//    private List<Donation> donations;
    // --------------------------------------------------------
    // @PrePersist — INSERT 이전에 기본값 자동 셋팅
    // --------------------------------------------------------
    @PrePersist
    public void prePersist() {

        if (this.userStatus == null) {
            this.userStatus = "ACTIVE";
        }

        if (this.userTrustStatus == null) {
            this.userTrustStatus = "GENERAL";  // 기본값
        }

        if (this.userAngelStatus == null) {
            this.userAngelStatus = "GENERAL";  // 기본값
        }

        if (this.userRole == null) {
            this.userRole = "USER";  // 기본값
        }

        if (this.userPoint == null) {
            this.userPoint = 0;  // 기본값
        }

        if (this.userTotalDonate == null) {
            this.userTotalDonate = 0L;  // 기본값
        }

        if (this.userCreatedAt == null) {
            this.userCreatedAt = LocalDateTime.now();  // 생성일시 자동
        }
    }
}
