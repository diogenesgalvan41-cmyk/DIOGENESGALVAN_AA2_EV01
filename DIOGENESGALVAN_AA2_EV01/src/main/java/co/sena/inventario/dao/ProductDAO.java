package co.sena.inventario.dao;

import co.sena.inventario.model.Product;
import co.sena.inventario.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    private static final String INSERT_SQL = "INSERT INTO product (code, name, description, quantity, price) VALUES (?, ?, ?, ?, ?);";
    private static final String SELECT_BY_ID = "SELECT * FROM product WHERE id = ?;";
    private static final String SELECT_ALL = "SELECT * FROM product;";
    private static final String UPDATE_SQL = "UPDATE product SET code = ?, name = ?, description = ?, quantity = ?, price = ? WHERE id = ?;";
    private static final String DELETE_SQL = "DELETE FROM product WHERE id = ?;";

    public int insert(Product product) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, product.getCode());
            ps.setString(2, product.getName());
            ps.setString(3, product.getDescription());
            ps.setInt(4, product.getQuantity());
            ps.setBigDecimal(5, product.getPrice());
            int affected = ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    product.setId(rs.getInt(1));
                }
            }
            return affected;
        }
    }

    public Product findById(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToProduct(rs);
                }
            }
        }
        return null;
    }

    public List<Product> findAll() throws Exception {
        List<Product> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRowToProduct(rs));
            }
        }
        return list;
    }

    public int update(Product product) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, product.getCode());
            ps.setString(2, product.getName());
            ps.setString(3, product.getDescription());
            ps.setInt(4, product.getQuantity());
            ps.setBigDecimal(5, product.getPrice());
            ps.setInt(6, product.getId());
            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws Exception {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private Product mapRowToProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setCode(rs.getString("code"));
        p.setName(rs.getString("name"));
        p.setDescription(rs.getString("description"));
        p.setQuantity(rs.getInt("quantity"));
        p.setPrice(rs.getBigDecimal("price"));
        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) p.setCreatedAt(ts.toLocalDateTime());
        return p;
    }
}
