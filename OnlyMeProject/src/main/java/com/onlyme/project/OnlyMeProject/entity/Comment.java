package com.onlyme.project.OnlyMeProject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "comment_tbl")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "comment_seq_gen")
    @SequenceGenerator(
            name = "comment_seq_gen",
            sequenceName = "COMMENT_SEQ",
            allocationSize = 1  // 1씩 증가
    )
    @Column(name = "comment_id")
    private Long commentId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "comment_content", nullable = false, length = 1000)
    private String commentContent;

    @Column(name = "comment_create_at", nullable = false)
    private LocalDateTime commentCreatedAt; // *now

    @PrePersist
    public void prePersist() {

        if (this.commentCreatedAt == null) {
            this.commentCreatedAt = LocalDateTime.now(); // 생성일 자동
        }
    }

}
