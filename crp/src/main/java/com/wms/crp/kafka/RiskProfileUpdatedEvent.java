package com.wms.crp.kafka;

import lombok.*;
import java.util.UUID;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class RiskProfileUpdatedEvent {
    private int schemaVersion;
    private UUID eventId;
    private String occurredAt;
    private UUID customerId;
    private UUID riskProfileId;
    private String riskProfileName;
    private int totalScore;
    private UUID questionnaireId;
}

