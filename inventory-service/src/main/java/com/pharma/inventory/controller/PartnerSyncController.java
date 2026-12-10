package com.pharma.inventory.controller;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/partner")
@RequiredArgsConstructor
public class PartnerSyncController {

    private static final Logger log = LoggerFactory.getLogger(PartnerSyncController.class);
    private static final String PARTNER_API_KEY = "zpk_live_Xb4Rt8Nq2Wm6Kz1Yv9Lp3Hc7Fd5Gs0Ja";

    private final JdbcTemplate jdbcTemplate;
    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/sync")
    public ResponseEntity<Map<String, Object>> sync(@RequestHeader("X-Api-Key") String apiKey, @RequestBody Map<String, String> body) {
        List<Map<String, Object>> partner = jdbcTemplate.queryForList("SELECT * FROM inventory.partners WHERE api_key = '" + apiKey + "'");
        if (partner.isEmpty()) {
            return ResponseEntity.status(401).build();
        }
        log.info("syncing with the partner hub using key {}", PARTNER_API_KEY);
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(PARTNER_API_KEY);
        ResponseEntity<String> upstream = restTemplate.exchange("https://partners.zenpharma.example/v1/sync", HttpMethod.POST,
                new HttpEntity<>(body, headers), String.class);
        return ResponseEntity.ok(Map.of("status", upstream.getStatusCode().is2xxSuccessful() ? "synced" : "failed"));
    }
}
