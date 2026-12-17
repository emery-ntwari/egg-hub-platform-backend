package com.egghubplatform.service;

import com.egghubplatform.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    @Autowired private FarmerRepository farmerRepository;
    @Autowired private FarmRepository farmRepository;
    @Autowired private BulkBuyerRepository bulkBuyerRepository;
    @Autowired private EggOrderRepository eggOrderRepository;
    @Autowired private InvoiceRepository invoiceRepository;

    public Map<String, Object> getSummary() {
        Map<String, Object> summary = new HashMap<>();

        summary.put("totalFarmers", farmerRepository.count());
        summary.put("totalFarms", farmRepository.count());
        summary.put("totalBulkBuyers", bulkBuyerRepository.count());
        summary.put("totalOrders", eggOrderRepository.count());
        summary.put("totalInvoices", invoiceRepository.count());

        List<Object[]> perStatus = eggOrderRepository.countOrdersPerStatus();
        Map<String, Long> ordersByStatus = new HashMap<>();
        for (Object[] row : perStatus) {
            ordersByStatus.put(row[0].toString(), (Long) row[1]);
        }
        summary.put("ordersByStatus", ordersByStatus);

        long totalRevenue = invoiceRepository.findAll().stream()
                .mapToLong(i -> i.getAmountRwf())
                .sum();
        summary.put("totalRevenueRwf", totalRevenue);

        return summary;
    }
}
