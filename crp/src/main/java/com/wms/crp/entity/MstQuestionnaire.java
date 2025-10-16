package com.wms.crp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "mst_questionnaires")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MstQuestionnaire {
    @Id
    @Column(name = "question_id")
    private UUID questionId;

    @Column(name = "question_text")
    private String questionText;

    @Column(name = "seq")
    private Integer seq;

    @Column(name = "is_active")
    private Boolean isActive;
}

