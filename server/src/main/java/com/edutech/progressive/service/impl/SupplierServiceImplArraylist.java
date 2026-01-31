package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.edutech.progressive.entity.Supplier;
import com.edutech.progressive.service.SupplierService;

public class SupplierServiceImplArraylist implements SupplierService {
    List<Supplier> supplierList= new ArrayList<>();
    public List<Supplier> getAllSuppliers(){
        return supplierList;
    }
    public int addSupplier(Supplier supplier){
        supplierList.add(supplier);
        return supplierList.size();
    }
    public List<Supplier> getAllSuppliersSortedByName(){
        Collections.sort(supplierList);
        return supplierList;
    }
    public void emptyArrayList(){

    }

}