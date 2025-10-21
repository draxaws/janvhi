package com.cbs.service;

import com.cbs.dao.BorrowRecordDao;
import com.cbs.dao.CycleDao;
import com.cbs.dao.jdbc.JdbcBorrowRecordDao;
import com.cbs.dao.jdbc.JdbcCycleDao;
import com.cbs.model.BorrowRecord;
import com.cbs.model.Cycle;

import java.util.List;

public class HistoryService {
    private final BorrowRecordDao borrowRecordDao = new JdbcBorrowRecordDao();
    private final CycleDao cycleDao = new JdbcCycleDao();

    public void printHistoryForStudent(String studentId) {
        List<BorrowRecord> list = borrowRecordDao.findByBorrower(studentId);
        if (list.isEmpty()) {
            System.out.println("No history.");
            return;
        }
        for (BorrowRecord r : list) {
            Cycle c = cycleDao.findById(r.getCycleId()).orElse(null);
            String cycleModel = c != null ? c.getModel() : r.getCycleId();
            System.out.println(r.getId() + " | cycle=" + cycleModel + " | borrowed=" + r.getBorrowedAt() + " | returned=" + r.getReturnedAt() + " | status=" + r.getStatus());
        }
    }
}
