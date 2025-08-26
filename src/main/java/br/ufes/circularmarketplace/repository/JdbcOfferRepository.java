package br.ufes.circularmarketplace.repository;

import br.ufes.circularmarketplace.db.Database;
import br.ufes.circularmarketplace.model.Offer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcOfferRepository implements OfferRepository {
    @Override
    public Offer save(Offer o) {
        try (Connection c = Database.get();
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO offers(item_idc,buyer_id,value,status,created_at) VALUES(?,?,?,?,?)",
                     Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, o.getItemIdC());
            ps.setLong(2, o.getBuyerId());
            ps.setDouble(3, o.getValue());
            ps.setString(4, o.getStatus().name());
            ps.setTimestamp(5, Timestamp.valueOf(o.getCreatedAt()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return new Offer(rs.getLong(1), o.getItemIdC(), o.getBuyerId(), o.getValue(), o.getStatus(), o.getCreatedAt());
            }
            return o;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public void updateStatus(Long id, Offer.Status status) {
        try (Connection c = Database.get();
             PreparedStatement ps = c.prepareStatement("UPDATE offers SET status=? WHERE id=?")) {
            ps.setString(1, status.name());
            ps.setLong(2, id);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<Offer> findByItem(String idc) {
        try (Connection c = Database.get();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM offers WHERE item_idc=? ORDER BY created_at DESC")) {
            ps.setString(1, idc);
            try (ResultSet rs = ps.executeQuery()) {
                List<Offer> list = new ArrayList<>();
                while (rs.next()) list.add(map(rs));
                return list;
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public List<Offer> findPendingForSeller(Long sellerId) {
        try (Connection c = Database.get();
             PreparedStatement ps = c.prepareStatement(
                "SELECT o.* FROM offers o JOIN items i ON i.idc = o.item_idc " +
                "WHERE i.seller_id = ? AND o.status='PENDING' ORDER BY o.created_at DESC")) {
            ps.setLong(1, sellerId);
            try (ResultSet rs = ps.executeQuery()) {
                List<Offer> list = new ArrayList<>();
                while (rs.next()) list.add(map(rs));
                return list;
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    @Override
    public Offer findById(Long id) {
        try (Connection c = Database.get();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM offers WHERE id=?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
                return null;
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    private Offer map(ResultSet rs) throws SQLException {
        return new Offer(
                rs.getLong("id"),
                rs.getString("item_idc"),
                rs.getLong("buyer_id"),
                rs.getDouble("value"),
                Offer.Status.valueOf(rs.getString("status")),
                rs.getTimestamp("created_at").toLocalDateTime()
        );
    }
}
