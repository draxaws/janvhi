package com.cbs.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class BorrowRecord {
    private String id; // UUID
    private String cycleId;
    private String borrowerId;
    private LocalDateTime borrowedAt;
    private LocalDateTime returnedAt; // nullable
    private String status; // BORROWED, RETURNED

    public BorrowRecord() {}

    public BorrowRecord(String id, String cycleId, String borrowerId, LocalDateTime borrowedAt, LocalDateTime returnedAt, String status) {
        this.id = id;
        this.cycleId = cycleId;
        this.borrowerId = borrowerId;
        this.borrowedAt = borrowedAt;
        this.returnedAt = returnedAt;
        this.status = status;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCycleId() { return cycleId; }
    public void setCycleId(String cycleId) { this.cycleId = cycleId; }

    public String getBorrowerId() { return borrowerId; }
    public void setBorrowerId(String borrowerId) { this.borrowerId = borrowerId; }

    public LocalDateTime getBorrowedAt() { return borrowedAt; }
    public void setBorrowedAt(LocalDateTime borrowedAt) { this.borrowedAt = borrowedAt; }

    public LocalDateTime getReturnedAt() { return returnedAt; }
    public void setReturnedAt(LocalDateTime returnedAt) { this.returnedAt = returnedAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BorrowRecord that = (BorrowRecord) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
