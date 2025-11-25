package com.onlyme.project.OnlyMeProject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notification")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "notification_seq_gen")
    @SequenceGenerator(
            name = "notification_seq_gen",
            sequenceName = "NOTIFICATION_SEQ",
            allocationSize = 1  // 1씩 증가
    )
    @Column(name = "noti_id")
    private Long notiId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "noti_content", nullable = false)
    private String notiContent;

    @Column(name = "noti_link_url")
    private String notiLinkUrl;

    @Column(name = "noti_is_read", nullable = false, length = 1)
    private String notiIsRead; // (*'N', 'Y')

    @Column(name = "noti_create_at", nullable = false)
    private LocalDateTime notiCreatedAt; // *now

    @PrePersist
    public void Prepersist() {

        if (this.notiIsRead == null) {
            this.notiIsRead = "N";
        }

        if (this.notiCreatedAt == null) {
            this.notiCreatedAt = LocalDateTime.now();
        }

    }
}
