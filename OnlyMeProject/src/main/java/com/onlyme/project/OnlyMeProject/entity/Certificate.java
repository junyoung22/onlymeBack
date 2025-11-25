package com.onlyme.project.OnlyMeProject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "certificate")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "certificate_seq_gen")
    @SequenceGenerator(
            name = "certificate_seq_gen",
            sequenceName = "CERTIFICATE_SEQ",
            allocationSize = 1  // 1씩 증가
    )
    @Column(name = "cert_id")
    private Long certId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "cert_image_url", nullable = false)
    private String certImageUrl;

    @Column(name = "cert_business_number")
    private String certBusinessNumber;

    @Column(name = "cert_status", nullable = false)
    private String certStatus; // (*'PENDING', 'APPROVED', 'REJECTED')

    @Column(name = "cert_create_at", nullable = false)
    private LocalDateTime certCreatedAt; // *now

    @Column(name = "cert_review_at")
    private LocalDateTime certReviewAt;

    @PrePersist
    public void prePersist() {

        if (this.certCreatedAt == null) {
            this.certCreatedAt = LocalDateTime.now(); // 생성일 자동
        }

        if (this.certStatus == null) {
            this.certStatus = "PENDING";
        }
    }

}
