package com.wms.customer.service;

import com.wms.customer.dto.request.KycRequest;
import com.wms.customer.dto.response.KycResponse;
import com.wms.customer.entity.MstCustomer;
import com.wms.customer.exception.BusinessException;
import com.wms.customer.repository.MstCustomerRepository;
import com.wms.customer.kafka.AuditEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class KycService {
    private final MstCustomerRepository repository;
    private final AuditEventProducer auditEventProducer;

    public KycResponse getStatus(UUID customerId) {
        MstCustomer c = repository.findById(customerId).orElseThrow(() -> new BusinessException("AUTH_INVALID_CREDENTIALS"));
        String status = (c.getNik() == null || c.getNik().equals("-")) ? "INCOMPLETE" : "COMPLETE";
        return KycResponse.builder().kycStatus(status).nik(c.getNik()).build();
    }

    public KycResponse submit(UUID customerId, KycRequest req) {
        if (req.getNik() == null || req.getNik().length() != 16 || !req.getNik().chars().allMatch(Character::isDigit)) {
            throw new BusinessException("KYC_VALIDATION_FAILED");
        }
        MstCustomer c = repository.findById(customerId).orElseThrow(() -> new BusinessException("AUTH_INVALID_CREDENTIALS"));
        c.setNik(req.getNik());
        repository.save(c);

        auditEventProducer.sendAuditEvent("KYC_UPDATED", c.getCustomerId().toString(), c.getEmail(), "SUCCESS", "KYC updated");
        return KycResponse.builder().kycStatus("COMPLETE").nik(c.getNik()).build();
    }
}
