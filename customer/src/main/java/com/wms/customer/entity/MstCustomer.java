package com.wms.customer.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "mst_customer")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MstCustomer {
    @Id
    @Column(name = "customer_id")
    private UUID customerId;

    @Column(name = "name")
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "password_hash")
    private String passwordHash;

    @Column(name = "nik")
    private String nik;

    @Column(name = "address")
    private String address;

    @Column(name = "id_risk_profile")
    private UUID idRiskProfile;

    @Column(name = "dob")
    private LocalDate dob;
}

