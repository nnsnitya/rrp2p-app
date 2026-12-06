package com.po.dtos.dashboard;

import java.util.Map;

public record DashboardDto(Map<String, Long> poStats, Map<String, Long> itemStats) {
}
