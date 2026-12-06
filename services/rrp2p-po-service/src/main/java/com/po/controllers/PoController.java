package com.po.controllers;

import com.po.dtos.dashboard.DashboardDto;
import com.po.services.PoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/po")
@RequiredArgsConstructor
public class PoController {
    private final PoService poService;

    @GetMapping("/sync")
    public ResponseEntity<String> syncPos() {
        try {
            poService.syncPurchaseOrders();

            return ResponseEntity.ok(
                    "SAP sync completed. Records processed: "
            );
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("SAP sync failed");
        }
    }
    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboardData() {
        DashboardDto dashboardData = null;
        try {
            dashboardData = poService.getDashboardData();
        } catch (Exception e) {
            log.error("No data found for dashboard");
        }
        return ResponseEntity.ok(dashboardData);
    }
}
