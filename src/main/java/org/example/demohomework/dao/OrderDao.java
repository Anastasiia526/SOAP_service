package org.example.demohomework.dao;

import org.example.demohomework.model.OrderInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderDao {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public OrderDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<OrderInfo> findAllOrders() {
        String sql = """
                SELECT c.name AS clientName,
                                   car.model AS carModel,
                                   car.price
                            FROM orders o
                            JOIN clients c ON o.client_id = c.id
                            JOIN cars car ON o.car_id = car.id""";

        return jdbcTemplate.query(sql, (rs, i) -> {
            OrderInfo order = new OrderInfo();
            order.setClientName(rs.getString("clientName"));
            order.setModel(rs.getString("carModel"));
            order.setPrice(rs.getDouble("price"));
            return order;
        });
    }

}
