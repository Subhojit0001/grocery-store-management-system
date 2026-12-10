package com.grocery.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import com.grocery.model.CartItem;
import com.grocery.util.DBConnection;

public class OrderDAO {

    public int placeOrder(int userId,
                          List<CartItem> cart,
                          double totalAmount) {

        int orderId = 0;
        Connection con = null;

        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);

            // Generate Order ID
            String orderIdQuery =
                    "SELECT ORDER_SEQ.NEXTVAL FROM DUAL";

            PreparedStatement orderIdPs =
                    con.prepareStatement(orderIdQuery);

            ResultSet rs = orderIdPs.executeQuery();

            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            // Insert into ORDERS
            String orderQuery =
                    "INSERT INTO ORDERS " +
                    "(ORDER_ID, USER_ID, ORDER_DATE, TOTAL_AMOUNT, STATUS) " +
                    "VALUES (?, ?, SYSDATE, ?, ?)";

            PreparedStatement orderPs =
                    con.prepareStatement(orderQuery);

            orderPs.setInt(1, orderId);
            orderPs.setInt(2, userId);
            orderPs.setDouble(3, totalAmount);
            orderPs.setString(4, "PLACED");

            orderPs.executeUpdate();

            // Insert order items
            String itemQuery =
                    "INSERT INTO ORDER_ITEMS " +
                    "(ORDER_ITEM_ID, ORDER_ID, PRODUCT_ID, QUANTITY, PRICE) " +
                    "VALUES (ORDER_ITEM_SEQ.NEXTVAL, ?, ?, ?, ?)";

            PreparedStatement itemPs =
                    con.prepareStatement(itemQuery);

            // Update product stock
            String stockQuery =
                    "UPDATE PRODUCTS " +
                    "SET STOCK = STOCK - ? " +
                    "WHERE PRODUCT_ID = ? " +
                    "AND STOCK >= ?";

            PreparedStatement stockPs =
                    con.prepareStatement(stockQuery);

            for (CartItem item : cart) {

                // Save order item
                itemPs.setInt(
                    1,
                    orderId
                );

                itemPs.setInt(
                    2,
                    item.getProduct().getProductId()
                );

                itemPs.setInt(
                    3,
                    item.getQuantity()
                );

                itemPs.setDouble(
                    4,
                    item.getProduct().getPrice()
                );

                itemPs.executeUpdate();


                // Reduce stock
                stockPs.setInt(
                    1,
                    item.getQuantity()
                );

                stockPs.setInt(
                    2,
                    item.getProduct().getProductId()
                );

                stockPs.setInt(
                    3,
                    item.getQuantity()
                );

                int stockUpdated =
                        stockPs.executeUpdate();

                // Not enough stock
                if (stockUpdated == 0) {

                    throw new Exception(
                        "Insufficient stock for product: "
                        + item.getProduct().getProductName()
                    );
                }
            }

            // Everything successful
            con.commit();

        } catch (Exception e) {

            e.printStackTrace();

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }

            orderId = 0;
        }

        return orderId;
    }
}