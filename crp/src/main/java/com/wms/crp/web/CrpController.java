package com.wms.crp.web;

import com.wms.crp.dto.CrpDtos.*;
import com.wms.crp.dto.request.SubmitAnswersRequest;
import com.wms.crp.service.AnswerService;
import com.wms.crp.service.QuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;
import java.util.UUID;

@RestController
@RequestMapping("/v1/crp")
@RequiredArgsConstructor
public class CrpController {
    private final QuestionService questionService;
    private final AnswerService answerService;
    private final MessageSource messageSource;

    @GetMapping("/questions")
    public ResponseEntity<ResponseWrapper<QuestionListResponse>> questions(Locale locale) {
        QuestionListResponse res = questionService.getActive();
        String msg = messageSource.getMessage("QUESTION_LIST_RETRIEVED", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(res, "QUESTION_LIST_RETRIEVED", msg));

    }

    @PostMapping("/answers/validate")
    public ResponseEntity<ResponseWrapper<ScoreResponse>> validate(@RequestHeader("X-User-Id") UUID userId, @RequestBody @Valid SubmitAnswersRequest req, Locale locale) {
        ScoreResponse res = answerService.validate(userId, req);
        String msg = messageSource.getMessage("QUESTIONNAIRE_PREVIEW_SUCCESS", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(res, "QUESTIONNAIRE_PREVIEW_SUCCESS", msg));
    }

    @PostMapping("/answers/save")
    public ResponseEntity<ResponseWrapper<SaveResponse>> save(@RequestHeader("X-User-Id") UUID userId, @RequestBody @Valid SubmitAnswersRequest req, Locale locale) {
        SaveResponse res = answerService.save(userId, req);
        String msg = messageSource.getMessage("QUESTIONNAIRE_SUBMIT_SUCCESS", null, locale);
        return ResponseEntity.ok(ApiResponseUtil.success(res, "QUESTIONNAIRE_SUBMIT_SUCCESS", msg));
    }
}
