package com.example.inventory.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.inventory.entity.InventoryRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InventoryRecordMapper extends BaseMapper<InventoryRecord> {
    List<InventoryRecord> findByRecordType(@Param("recordType") Integer recordType);
    List<InventoryRecord> findByStatus(@Param("status") String status);
    List<InventoryRecord> findByCheckerId(@Param("checkerId") Long checkerId);
}