package com.po.services;

import com.po.dtos.dashboard.DashboardDto;

public interface PoService {
    void syncPurchaseOrders() throws Exception;
    DashboardDto getDashboardData() throws Exception;
}
