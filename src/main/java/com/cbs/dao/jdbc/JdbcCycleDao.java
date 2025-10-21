package com.cbs.dao.jdbc;

import com.cbs.dao.CycleDao;
import com.cbs.db.ConnectionManager;
import com.cbs.model.Cycle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcCycleDao implements CycleDao {
    @Override
    public void insert(Cycle cycle) {
        String sql = "INSERT INTO cycles(id, owner_id, model, description, location, available) VALUES(?,?,?,?,?,?)";
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cycle.getId());
            ps.setString(2, cycle.getOwnerId());
            ps.setString(3, cycle.getModel());
            ps.setString(4, cycle.getDescription());
            ps.setString(5, cycle.getLocation());
            ps.setBoolean(6, cycle.isAvailable());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Optional<Cycle> findById(String id) {
        String sql = "SELECT id,owner_id,model,description,location,available FROM cycles WHERE id=?";
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<Cycle> findByOwner(String ownerId) {
        String sql = "SELECT id,owner_id,model,description,location,available FROM cycles WHERE owner_id=?";
        List<Cycle> list = new ArrayList<>();
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }

    @Override
    public List<Cycle> findAvailable() {
        String sql = "SELECT id,owner_id,model,description,location,available FROM cycles WHERE available=true";
        List<Cycle> list = new ArrayList<>();
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }

    @Override
    public void update(Cycle cycle) {
        String sql = "UPDATE cycles SET description=?, location=?, available=? WHERE id=?";
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cycle.getDescription());
            ps.setString(2, cycle.getLocation());
            ps.setBoolean(3, cycle.isAvailable());
            ps.setString(4, cycle.getId());
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public void delete(String id) {
        String sql = "DELETE FROM cycles WHERE id=? AND available=true";
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<Cycle> search(String model, String location, String ownerEmailLike) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT c.id,c.owner_id,c.model,c.description,c.location,c.available FROM cycles c ")
          .append("JOIN students s ON s.id=c.owner_id WHERE 1=1");
        List<Object> params = new ArrayList<>();
        if (model != null && !model.isBlank()) {
            sb.append(" AND c.model LIKE ?");
            params.add("%" + model + "%");
        }
        if (location != null && !location.isBlank()) {
            sb.append(" AND c.location LIKE ?");
            params.add("%" + location + "%");
        }
        if (ownerEmailLike != null && !ownerEmailLike.isBlank()) {
            sb.append(" AND s.email LIKE ?");
            params.add("%" + ownerEmailLike + "%");
        }
        List<Cycle> list = new ArrayList<>();
        try (Connection c = ConnectionManager.getConnection(); PreparedStatement ps = c.prepareStatement(sb.toString())) {
            int i = 1;
            for (Object p : params) ps.setObject(i++, p);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return list;
    }

    private Cycle map(ResultSet rs) throws SQLException {
        return new Cycle(
                rs.getString("id"),
                rs.getString("owner_id"),
                rs.getString("model"),
                rs.getString("description"),
                rs.getString("location"),
                rs.getBoolean("available")
        );
    }
}
