package com.wms.crp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "customer_answers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerAnswer {
    @Id
    @Column(name = "customer_answer_id")
    private UUID customerAnswerId;

    @Column(name = "id_customer")
    private UUID idCustomer;

    @Column(name = "id_question")
    private UUID idQuestion;

    @Column(name = "id_answer")
    private UUID idAnswer;
}

