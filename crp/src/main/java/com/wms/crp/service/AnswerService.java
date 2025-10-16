package com.wms.crp.service;

import com.wms.crp.dto.CrpDtos.*;
import com.wms.crp.dto.request.SubmitAnswersRequest;
import com.wms.crp.entity.CustomerAnswer;
import com.wms.crp.kafka.AuditEventProducer;
import com.wms.crp.kafka.RiskProfileUpdatedEvent;
import com.wms.crp.repository.CustomerAnswerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AnswerService {
    private final ScoringService scoringService;
    private final CustomerAnswerRepository answerRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final AuditEventProducer auditEventProducer;

    public ScoreResponse validate(UUID customerId, SubmitAnswersRequest req) {
        return scoringService.calculate(req.getAnswers());
    }

    public SaveResponse save(UUID customerId, SubmitAnswersRequest req) {

        List<CustomerAnswer> rows = req.getAnswers().stream()
                .map(a -> CustomerAnswer.builder()
                        .customerAnswerId(UUID.randomUUID())
                        .idCustomer(customerId)
                        .idQuestion(a.getQuestionId())
                        .idAnswer(a.getAnswerId())
                        .build()).toList();
        answerRepository.saveAll(rows);

        ScoreResponse score = scoringService.calculate(req.getAnswers());

        // Produce audit event
        auditEventProducer.sendAuditEvent("CRP_RESULT_SAVED", String.valueOf(customerId), null, "SUCCESS", "CRP results saved");

        // Notify customer-service about updated risk profile
        RiskProfileUpdatedEvent evt = RiskProfileUpdatedEvent.builder()
                .schemaVersion(1)
                .eventId(UUID.randomUUID())
                .occurredAt(OffsetDateTime.now().toString())
                .customerId(customerId)
                .riskProfileId(score.getRiskProfile().getRiskProfileId())
                .riskProfileName(score.getRiskProfile().getRiskProfileName())
                .totalScore(score.getTotalScore())
                .questionnaireId(null)
                .build();
        kafkaTemplate.send("crp.riskprofile.updated", evt);
        log.info("Sent riskprofile.updated for customerId={} riskProfileId={} score={}", customerId, evt.getRiskProfileId(), evt.getTotalScore());



        return SaveResponse.builder()
                .customerId(customerId)
                .questionnaireId(null)
                .totalScore(score.getTotalScore())
                .riskProfile(score.getRiskProfile())
                .build();
    }
}
