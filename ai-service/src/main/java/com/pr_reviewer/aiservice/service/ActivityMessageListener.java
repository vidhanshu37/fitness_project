package com.pr_reviewer.aiservice.service;

import com.pr_reviewer.aiservice.model.Activity;
import com.pr_reviewer.aiservice.model.Recommendation;
import com.pr_reviewer.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityMessageListener {

    private final ActivityAiService activityAiService;
    private final RecommendationRepository recommendationRepository;
    private Recommendation recommendation;

    @KafkaListener(topics = "${kafka.topic.name}", groupId = "activity-processor-group")
    public void processActivity(Activity activity) {
        log.info("Received activity message: {}", activity);
        recommendation = activityAiService.generateRecommendation(activity);

        recommendationRepository.save(recommendation);
        log.info("Saved recommendation: {}", recommendation);
    }
}
