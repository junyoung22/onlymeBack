package com.onlyme.project.OnlyMeProject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "project_cheer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectCheer {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cheer_seq_gen")
    @SequenceGenerator(
            name = "cheer_seq_gen",
            sequenceName = "CHEER_SEQ",
            allocationSize = 1  // 1씩 증가
    )
    @Column(name = "cheer_id")
    private Long cheerId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "cheer_create_at", nullable = false)
    private LocalDateTime cheerCreatedAt; // *now

    @PrePersist
    public void prePersist() {

        if (this.cheerCreatedAt == null) {
            this.cheerCreatedAt = LocalDateTime.now(); // 생성일 자동
        }

    }
}
