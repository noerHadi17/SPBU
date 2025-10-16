package com.wms.crp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "mst_answers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MstAnswer {
    @Id
    @Column(name = "answer_id")
    private UUID answerId;

    @Column(name = "id_question")
    private UUID idQuestion;

    @Column(name = "answer_text")
    private String answerText;

    @Column(name = "score_value")
    private Integer scoreValue;

    @Column(name = "seq")
    private Integer seq;
}

