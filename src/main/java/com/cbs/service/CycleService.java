package com.cbs.service;

import com.cbs.dao.BorrowRecordDao;
import com.cbs.dao.CycleDao;
import com.cbs.dao.StudentDao;
import com.cbs.dao.jdbc.JdbcBorrowRecordDao;
import com.cbs.dao.jdbc.JdbcCycleDao;
import com.cbs.dao.jdbc.JdbcStudentDao;
import com.cbs.model.BorrowRecord;
import com.cbs.model.Cycle;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class CycleService {
    private final CycleDao cycleDao = new JdbcCycleDao();
    private final BorrowRecordDao borrowRecordDao = new JdbcBorrowRecordDao();
    private final StudentDao studentDao = new JdbcStudentDao();

    public void addCycle(String ownerId, String model, String description, String location) {
        if (model == null || model.isBlank() || location == null || location.isBlank()) {
            throw new IllegalArgumentException("Model and location are required");
        }
        if (studentDao.findById(ownerId).isEmpty()) throw new IllegalArgumentException("Owner not found");
        Cycle c = new Cycle(UUID.randomUUID().toString(), ownerId, model, description, location, true);
        cycleDao.insert(c);
    }

    public void updateCycle(String ownerId, String cycleId, String newDescription, String newLocation) {
        Cycle c = cycleDao.findById(cycleId).orElseThrow(() -> new IllegalArgumentException("Cycle not found"));
        if (!c.getOwnerId().equals(ownerId)) throw new IllegalArgumentException("Not your cycle");
        c.setDescription(newDescription);
        c.setLocation(newLocation);
        cycleDao.update(c);
    }

    public void removeCycle(String ownerId, String cycleId) {
        Cycle c = cycleDao.findById(cycleId).orElseThrow(() -> new IllegalArgumentException("Cycle not found"));
        if (!c.getOwnerId().equals(ownerId)) throw new IllegalArgumentException("Not your cycle");
        if (!c.isAvailable()) throw new IllegalArgumentException("Cycle currently borrowed");
        cycleDao.delete(cycleId);
    }

    public List<Cycle> getCyclesByOwner(String ownerId) {
        return cycleDao.findByOwner(ownerId);
    }

    public List<Cycle> getAvailableCycles() {
        return cycleDao.findAvailable();
    }

    public void borrowCycle(String borrowerId, String cycleId) {
        Cycle c = cycleDao.findById(cycleId).orElseThrow(() -> new IllegalArgumentException("Cycle not found"));
        if (c.getOwnerId().equals(borrowerId)) throw new IllegalArgumentException("Cannot borrow your own cycle");
        if (!c.isAvailable()) throw new IllegalArgumentException("Cycle unavailable");
        if (borrowRecordDao.findActiveByCycleId(cycleId).isPresent()) throw new IllegalStateException("Double booking prevented");
        c.setAvailable(false);
        cycleDao.update(c);
        BorrowRecord r = new BorrowRecord(UUID.randomUUID().toString(), cycleId, borrowerId, LocalDateTime.now(), null, "BORROWED");
        borrowRecordDao.insert(r);
    }

    public void returnCycle(String borrowerId, String cycleId) {
        BorrowRecord r = borrowRecordDao.findActiveByCycleId(cycleId).orElseThrow(() -> new IllegalArgumentException("No active borrow"));
        if (!r.getBorrowerId().equals(borrowerId)) throw new IllegalArgumentException("You didn't borrow this cycle");
        r.setReturnedAt(LocalDateTime.now());
        r.setStatus("RETURNED");
        borrowRecordDao.update(r);
        Cycle c = cycleDao.findById(cycleId).orElseThrow();
        c.setAvailable(true);
        cycleDao.update(c);
    }

    public List<Cycle> search(String model, String location, String ownerEmail) {
        return cycleDao.search(model, location, ownerEmail);
    }
}
