package com.onlyme.project.OnlyMeProject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "project")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "project_seq_gen")
    @SequenceGenerator(
            name = "project_seq_gen",
            sequenceName = "PROJECT_SEQ",
            allocationSize = 1  // 1씩 증가
    )
    @Column(name = "project_id")
    private Long projectId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "project_title", nullable = false)
    private String projectTitle;

    @Column(name = "project_content", nullable = false)
    private String projectContent;
    // 현재가격
    @Column(name = "project_current_amount", nullable = false)
    private Long projectCurrentAmount; // *0L
    // 목표가격
    @Column(name = "project_target_amount", nullable = false)
    private Long projectTargetAmount;
    // 조회수
    @Column(name = "project_view_count", nullable = false)
    private Integer projectViewCount;  // *0

    @Column(name = "project_image_url")
    private String projectImageUrl;

    @Column(name = "project_address")
    private String projectAddress;
    // 위도
    @Column(name = "project_latitude", precision = 10, scale = 7)
    private BigDecimal projectLatitude;
    // 경도
    @Column(name = "project_longitude", precision = 10, scale = 7)
    private BigDecimal projectLongitude;

    @Column(name = "project_start_date", nullable = false)
    private LocalDateTime projectStartDate;

    @Column(name = "project_end_date", nullable = false)
    private LocalDateTime projectEndDate;

    @Column(name = "project_create_at", nullable = false)
    private LocalDateTime projectCreatedAt; // *now

//    @OneToMany(mappedBy = "project")
//    private List<Comment> comments;
//
//    @OneToMany(mappedBy = "project")
//    private List<Donation> donations;
@PrePersist
public void prePersist() {

    if (this.projectCurrentAmount == null) {
        this.projectCurrentAmount = 0L;   // 기본값
    }

    if (this.projectViewCount == null) {
        this.projectViewCount = 0;        // 기본값
    }

    if (this.projectCreatedAt == null) {
        this.projectCreatedAt = LocalDateTime.now(); // 생성일 자동
    }
}
}
