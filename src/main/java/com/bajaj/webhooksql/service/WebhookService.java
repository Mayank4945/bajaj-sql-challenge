package com.bajaj.webhooksql.service;

import com.bajaj.webhooksql.model.SqlSubmission;
import com.bajaj.webhooksql.model.WebhookRequest;
import com.bajaj.webhooksql.model.WebhookResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class WebhookService {

    private static final Logger logger = LoggerFactory.getLogger(WebhookService.class);

    private final WebClient webClient;

    @Value("${api.generate-webhook}")
    private String generateWebhookUrl;

    @Value("${api.submit-webhook}")
    private String submitWebhookUrl;

    @Value("${app.name}")
    private String appName;

    @Value("${app.regNo}")
    private String regNo;

    @Value("${app.email}")
    private String email;

    public WebhookService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    /**
     * Generate webhook by sending POST request
     */
    public WebhookResponse generateWebhook() {
        logger.info("Generating webhook for regNo: {}", regNo);

        WebhookRequest request = new WebhookRequest(appName, regNo, email);

        try {
            WebhookResponse response = webClient.post()
                    .uri(generateWebhookUrl)
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .body(Mono.just(request), WebhookRequest.class)
                    .retrieve()
                    .bodyToMono(WebhookResponse.class)
                    .block();

            logger.info("Webhook generated successfully: {}", response);
            return response;

        } catch (Exception e) {
            logger.error("Error generating webhook: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to generate webhook", e);
        }
    }

    /**
     * Submit SQL solution to webhook URL
     */
    public void submitSolution(String webhookUrl, String accessToken, String sqlQuery) {
        logger.info("Submitting solution to webhook URL: {}", webhookUrl);

        SqlSubmission submission = new SqlSubmission(sqlQuery);

        try {
            String response = webClient.post()
                    .uri(submitWebhookUrl)
                    .header(HttpHeaders.AUTHORIZATION, accessToken)
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .body(Mono.just(submission), SqlSubmission.class)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            logger.info("Solution submitted successfully. Response: {}", response);

        } catch (Exception e) {
            logger.error("Error submitting solution: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to submit solution", e);
        }
    }
}
