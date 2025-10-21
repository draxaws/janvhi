package com.cbs.dao;

import com.cbs.model.BorrowRecord;

import java.util.List;
import java.util.Optional;

public interface BorrowRecordDao {
    void insert(BorrowRecord record);
    Optional<BorrowRecord> findActiveByCycleId(String cycleId);
    List<BorrowRecord> findByBorrower(String borrowerId);
    List<BorrowRecord> findByCycle(String cycleId);
    void update(BorrowRecord record);
}
