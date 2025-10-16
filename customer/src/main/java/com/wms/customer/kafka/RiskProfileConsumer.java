package com.wms.customer.kafka;

import com.wms.customer.repository.MstCustomerRepository;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "kafka", name = "enabled", havingValue = "true")
@Slf4j
public class RiskProfileConsumer {
    private final MstCustomerRepository repository;

    @KafkaListener(topics = "crp.riskprofile.updated", containerFactory = "riskProfileUpdatedFactory")
    public void handle(@Payload RiskProfileUpdatedEvent evt) {
        if (evt == null || evt.getCustomerId() == null || evt.getRiskProfileId() == null) return;
        repository.findById(evt.getCustomerId()).ifPresent(c -> {
            c.setIdRiskProfile(evt.getRiskProfileId());
            repository.save(c);
            log.info("Updated id_risk_profile for customerId={} -> {}", c.getCustomerId(), c.getIdRiskProfile());
        });
    }
}
