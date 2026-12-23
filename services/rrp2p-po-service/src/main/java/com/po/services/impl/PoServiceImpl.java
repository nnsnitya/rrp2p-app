package com.po.services.impl;

import com.po.config.SapApiClient;
import com.po.dtos.PoRespDto;
import com.po.dtos.dashboard.DashboardDto;
import com.po.entities.*;
import com.po.mappers.*;
import com.po.repositories.*;
import com.po.services.PoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PoServiceImpl implements PoService {

    private final SapApiClient sapApiClient;
    private final ObjectMapper objectMapper;

    private final PoDetailRepository poDetailRepo;
    private final PoHistoryRepository historyRepo;
    private final PoItemRepository itemRepo;
    private final PoMaterialRepository materialRepo;
    private final PoPaymentRepository paymentRepo;
    private final PoPlantRepository plantRepo;
    private final PoReceiptRepository receiptRepo;
    private final PoScheduleRepository scheduleRepo;
    private final PoStateRepository stateRepo;
    private final StorageRepository storageRepo;
    private final VendorRepository vendorRepo;

    private final PoDetailMapper poMapper;
    private final PoHistoryMapper historyMapper;
    private final PoItemMapper itemMapper;
    private final PoMaterialMapper materialMapper;
    private final PoPaymentMapper paymentMapper;
    private final PoPlantMapper plantMapper;
    private final PoReceiptMapper receiptMapper;
    private final PoScheduleMapper scheduleMapper;
    private final PoStateMapper stateMapper;
    private final StorageMapper storageMapper;
    private final VendorMapper vendorMapper;

    //save po detail
//    public void savePoDetail(List<PO_DATA> poDataList)

    @Override
    public void syncPurchaseOrders() throws Exception {
        String respJson = sapApiClient.fetchPurchaseOrders();
        PoRespDto respObj = objectMapper.readValue(
                respJson,
                new TypeReference<PoRespDto>() {

                }
        );

        List<PoDetail> poDetails = poDetailRepo.saveAll(poMapper.toEntityList(respObj.PO_DATA()));
        List<PoHistory> histories = historyRepo.saveAll(historyMapper.toEntityList(respObj.HISTORY()));
        List<PoItem> items = itemRepo.saveAll(itemMapper.toEntityList(respObj.PO_ITMS()));
        List<PoMaterial> materials = materialRepo.saveAll(materialMapper.toEntityList(respObj.MATERIAL()));
        List<PoPayment> payments = paymentRepo.saveAll(paymentMapper.toEntityList(respObj.PAYMNT()));
        List<PoPlant> plants = plantRepo.saveAll(plantMapper.toEntityList(respObj.PLANT()));
        List<PoReceipt> receipts = receiptRepo.saveAll(receiptMapper.toEntityList(respObj.RCPT()));
        List<PoSchedule> schedules = scheduleRepo.saveAll(scheduleMapper.toEntityList(respObj.SCHEDULE()));
        List<PoState> states = stateRepo.saveAll(stateMapper.toEntityList(respObj.PO_STATE()));
        List<Storage> storages = storageRepo.saveAll(storageMapper.toEntityList(respObj.STORE()));
        List<Vendor> vendors = vendorRepo.saveAll(vendorMapper.toEntityList(respObj.VENDOR()));

    }

    @Override
    public DashboardDto getDashboardData() throws Exception {
        LocalDateTime fromDate = LocalDate.now().minusDays(30).atStartOfDay();
        Map<String, Long> poStats = new HashMap<>();
        Map<String, Long> itemStats = new HashMap<>();
        poDetailRepo.getPoCountByState(fromDate)
                .forEach(row -> poStats.put((String) row[0], (Long) row[1]));
        itemRepo.getItemCountByState(fromDate)
                .forEach(row -> itemStats.put((String) row[0], (Long) row[1]));
        return new DashboardDto(poStats, itemStats,
                poStats.values().stream().mapToLong(Long::longValue).sum(),
                itemStats.values().stream().mapToLong(Long::longValue).sum());

    }
}
