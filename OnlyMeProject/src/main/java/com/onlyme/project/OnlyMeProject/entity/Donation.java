package com.onlyme.project.OnlyMeProject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "donation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "donate_seq_gen")
    @SequenceGenerator(
            name = "donate_seq_gen",
            sequenceName = "DONATE_SEQ",
            allocationSize = 1  // 1씩 증가
    )
    @Column(name = "donate_id")
    private Long donateId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "donate_amount", nullable = false)
    private Long donateAmount;

    @Column(name = "donate_create_at", nullable = false)
    private LocalDateTime donateCreatedAt; // *now

    @PrePersist
    public void prePersist() {

        if (this.donateCreatedAt == null) {
            this.donateCreatedAt = LocalDateTime.now(); // 생성일 자동
        }
    }
}