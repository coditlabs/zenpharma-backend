package com.pharma.inventory.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventorySearchController {

    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/search")
    public ResponseEntity<List<Map<String, Object>>> search(@RequestParam String q) {
        String sql = "SELECT * FROM inventory.inventory_items WHERE product_name LIKE '%" + q + "%'";
        return ResponseEntity.ok(jdbcTemplate.queryForList(sql));
    }

    @GetMapping("/search-safe")
    public ResponseEntity<List<Map<String, Object>>> searchSafe(@RequestParam String q) {
        return ResponseEntity.ok(jdbcTemplate.queryForList(
                "SELECT * FROM inventory.inventory_items WHERE product_name LIKE ?", "%" + q + "%"));
    }
}
