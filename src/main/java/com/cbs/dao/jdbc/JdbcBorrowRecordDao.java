package com.cbs.dao.jdbc;

import com.cbs.dao.BorrowRecordDao;
import com.cbs.db.ConnectionManager;
import com.cbs.model.BorrowRecord;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcBorrowRecordDao implements BorrowRecordDao {
    @Override
    public void insert(BorrowRecord r) {
        String sql = "INSERT INTO borrow_records(id, cycle_id, borrower_id, borrowed_at, returned_at, status) VALUES(?,?,?,?,?,?)";
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, r.getId());
            ps.setString(2, r.getCycleId());
            ps.setString(3, r.getBorrowerId());
            ps.setTimestamp(4, Timestamp.valueOf(r.getBorrowedAt()));
            if (r.getReturnedAt() == null) {
                ps.setNull(5, Types.TIMESTAMP);
            } else {
                ps.setTimestamp(5, Timestamp.valueOf(r.getReturnedAt()));
            }
            ps.setString(6, r.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Optional<BorrowRecord> findActiveByCycleId(String cycleId) {
        String sql = "SELECT id,cycle_id,borrower_id,borrowed_at,returned_at,status FROM borrow_records WHERE cycle_id=? AND status='BORROWED' ORDER BY borrowed_at DESC LIMIT 1";
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cycleId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<BorrowRecord> findByBorrower(String borrowerId) {
        String sql = "SELECT id,cycle_id,borrower_id,borrowed_at,returned_at,status FROM borrow_records WHERE borrower_id=? ORDER BY borrowed_at DESC";
        List<BorrowRecord> list = new ArrayList<>();
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, borrowerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }

    @Override
    public List<BorrowRecord> findByCycle(String cycleId) {
        String sql = "SELECT id,cycle_id,borrower_id,borrowed_at,returned_at,status FROM borrow_records WHERE cycle_id=? ORDER BY borrowed_at DESC";
        List<BorrowRecord> list = new ArrayList<>();
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cycleId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }

    @Override
    public void update(BorrowRecord r) {
        String sql = "UPDATE borrow_records SET returned_at=?, status=? WHERE id=?";
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (r.getReturnedAt() == null) {
                ps.setNull(1, Types.TIMESTAMP);
            } else {
                ps.setTimestamp(1, Timestamp.valueOf(r.getReturnedAt()));
            }
            ps.setString(2, r.getStatus());
            ps.setString(3, r.getId());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    private BorrowRecord map(ResultSet rs) throws SQLException {
        Timestamp borrowedTs = rs.getTimestamp("borrowed_at");
        Timestamp returnedTs = rs.getTimestamp("returned_at");
        LocalDateTime borrowedAt = borrowedTs != null ? borrowedTs.toLocalDateTime() : null;
        LocalDateTime returnedAt = returnedTs != null ? returnedTs.toLocalDateTime() : null;
        return new BorrowRecord(
                rs.getString("id"),
                rs.getString("cycle_id"),
                rs.getString("borrower_id"),
                borrowedAt,
                returnedAt,
                rs.getString("status")
        );
    }
}
