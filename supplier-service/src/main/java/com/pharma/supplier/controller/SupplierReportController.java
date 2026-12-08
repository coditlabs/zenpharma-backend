package com.pharma.supplier.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierReportController {

    @GetMapping("/{id}/report")
    public ResponseEntity<String> report(@PathVariable String id) throws IOException, InterruptedException {
        Process process = Runtime.getRuntime().exec("/opt/reports/supplier-report.sh " + id);
        String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        process.waitFor();
        return ResponseEntity.ok(output);
    }
}
