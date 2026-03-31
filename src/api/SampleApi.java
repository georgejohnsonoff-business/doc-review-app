package com.capillary.sample.api;

import org.springframework.web.bind.annotation.*;

/**
 * Sample API controller simulating a loyalty/rewards microservice.
 * This file exists to trigger documentation checks in the CI workflow.
 */
@RestController
@RequestMapping("/api/v1")
public class SampleApi {

    /**
     * GET /api/v1/health
     * Returns service health status.
     */
    @GetMapping("/health")
    public String health() {
        return "{\"status\": \"ok\"}";
    }

    /**
     * POST /api/v1/members/enroll
     * Enrols a new loyalty member.
     *
     * Request body:
     *   { "mobile": "91XXXXXXXXXX", "firstName": "John", "lastName": "Doe" }
     *
     * Response:
     *   { "memberId": "MEM123", "status": "enrolled" }
     */
    @PostMapping("/members/enroll")
    public String enrollMember(@RequestBody String body) {
        return "{\"memberId\": \"MEM123\", \"status\": \"enrolled\"}";
    }

    /**
     * POST /api/v1/transactions/add
     * Adds a transaction and awards loyalty points.
     *
     * Request body:
     *   { "memberId": "MEM123", "amount": 500.0, "storeCode": "STORE01" }
     *
     * Response:
     *   { "transactionId": "TXN456", "pointsAwarded": 50 }
     */
    @PostMapping("/transactions/add")
    public String addTransaction(@RequestBody String body) {
        return "{\"transactionId\": \"TXN456\", \"pointsAwarded\": 50}";
    }
}
