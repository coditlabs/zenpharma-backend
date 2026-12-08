package com.pharma.manufacturing.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/manufacturing")
@RequiredArgsConstructor
public class BatchNoteController {

    private final JdbcTemplate jdbcTemplate;

    public record NoteRequest(String batchNumber, String text) {}

    @PostMapping("/notes")
    public ResponseEntity<Map<String, String>> addNote(@RequestBody NoteRequest request) {
        jdbcTemplate.update("INSERT INTO manufacturing.batch_notes (batch_number, note) VALUES ('"
                + request.batchNumber() + "', '" + request.text() + "')");
        return ResponseEntity.ok(Map.of("status", "saved"));
    }
}
