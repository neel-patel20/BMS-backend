package com.neel.opl.hospital_service.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BloodRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String blood_group;
    private Double blood_qty;
    private LocalDate required_date;
    private LocalDateTime localDateTime;
    @Enumerated(value = EnumType.STRING)
    private BloodReqStatus status;

    @PrePersist
    public void prePersist() {
        status = BloodReqStatus.PENDING;
    }
    @ManyToOne
    @JoinColumn(name = "hospital_id")
    private Hospital hospital;


}
