package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.entity.Warehouse;
import com.edutech.progressive.service.WarehouseService;

public class WarehouseServiceImplArraylist implements WarehouseService {
    List<Warehouse> wareList= new ArrayList<>();
    @Override
    public List<Warehouse> getAllWarehouses() {
        return wareList;
    }
    @Override
    public int addWarehouse(Warehouse warehouse) {
        wareList.add(warehouse);
        return wareList.size();
    }
    @Override
    public List<Warehouse> getWarehousesSortedByCapacity() {
        Collections.sort(wareList);
        return wareList;
    }


}