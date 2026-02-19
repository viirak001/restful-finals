package com.virak.restfulfinals.modelEntity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import java.sql.Timestamp;

@Getter
@Setter
@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String entityName;

    @Column(nullable = false)
    private Integer entityId;

    @Column(nullable = false)
    private String action;

    @Column(nullable = false)
    private String username;

    @CreationTimestamp
    @Column(nullable = false)
    private Timestamp actionTime;
}
