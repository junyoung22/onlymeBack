package com.onlyme.project.OnlyMeProject.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "payment_seq_gen")
    @SequenceGenerator(
            name = "payment_seq_gen",
            sequenceName = "PAYMENT_SEQ",
            allocationSize = 1  // 1씩 증가
    )
    @Column(name = "pay_id")
    private Long payId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "pay_transaction_id", nullable = false, unique = true)
    private String payTransactionId;

    @Column(name = "pay_amount", nullable = false)
    private Long payAmount;

    @Column(name = "pay_gateway")
    private String payGateway;

    @Column(name = "pay_status", nullable = false)
    private String payStatus; // (*'ACTIVE', 'DISABLED')

    @Column(name = "pay_create_at", nullable = false)
    private LocalDateTime payCreatedAt; // *now

    @PrePersist
    public void prePersist() {

        if (this.payCreatedAt == null) {
            this.payCreatedAt = LocalDateTime.now(); // 생성일 자동
        }

        if (this.payStatus == null) {
            this.payStatus = "ACTIVE";
        }
    }

}
