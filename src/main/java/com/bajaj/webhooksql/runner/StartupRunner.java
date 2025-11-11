package com.bajaj.webhooksql.runner;

import com.bajaj.webhooksql.model.WebhookResponse;
import com.bajaj.webhooksql.service.SqlService;
import com.bajaj.webhooksql.service.WebhookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * ApplicationRunner that executes on startup
 * No controller is needed - this runs automatically when the app starts
 */
@Component
public class StartupRunner implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(StartupRunner.class);

    private final WebhookService webhookService;
    private final SqlService sqlService;

    public StartupRunner(WebhookService webhookService, SqlService sqlService) {
        this.webhookService = webhookService;
        this.sqlService = sqlService;
    }

    @Override
    public void run(ApplicationArguments args) {
        logger.info("=== Starting Webhook SQL Challenge ===");

        try {
            // Step 1: Generate webhook and get access token
            logger.info("Step 1: Generating webhook...");
            WebhookResponse webhookResponse = webhookService.generateWebhook();

            if (webhookResponse == null) {
                logger.error("Failed to generate webhook - received null response");
                return;
            }

            String webhookUrl = webhookResponse.getWebhook();
            String accessToken = webhookResponse.getAccessToken();

            logger.info("Webhook URL: {}", webhookUrl);
            logger.info("Access Token received: {}", accessToken != null ? "Yes" : "No");

            // Step 2: Generate SQL query solution
            logger.info("Step 2: Generating SQL query solution...");
            String sqlQuery = sqlService.generateSqlQuery();
            logger.info("SQL Query generated:");
            logger.info("{}", sqlQuery);

            // Step 3: Submit the solution
            logger.info("Step 3: Submitting solution to webhook...");
            webhookService.submitSolution(webhookUrl, accessToken, sqlQuery);

            logger.info("=== Challenge completed successfully! ===");

        } catch (Exception e) {
            logger.error("Error during execution: {}", e.getMessage(), e);
        }
    }
}
