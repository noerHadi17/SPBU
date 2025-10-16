package com.wms.crp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "mst_riskprofiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MstRiskProfile {
    @Id
    @Column(name = "risk_profile_id")
    private UUID riskProfileId;

    @Column(name = "profile_type")
    private String profileType;

    @Column(name = "score_min")
    private Integer scoreMin;

    @Column(name = "score_max")
    private Integer scoreMax;
}

