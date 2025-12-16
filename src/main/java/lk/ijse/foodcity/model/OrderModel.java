package lk.ijse.foodcity.model;

import lk.ijse.foodcity.db.DBConnection;
import lk.ijse.foodcity.dto.OrderDTO;
import lk.ijse.foodcity.util.CrudUtil;

import java.sql.Connection;
import java.sql.ResultSet;

public class OrderModel {
    private final OrderItemModel orderItemModel = new OrderItemModel();

    public boolean placeOrder(OrderDTO orderDTO) throws Exception {
        Connection conn = DBConnection.getInstance().getConnection();
        try {
            conn.setAutoCommit(false);

            boolean result = CrudUtil.execute(
                    "INSERT INTO `order` (date,customer_id)VALUES (?,?)",
                    orderDTO.getOrderDate(),
                    orderDTO.getCustomerId()
            );

            if (result) {
                ResultSet rs = CrudUtil.execute(
                        "SELECT id FROM `order` ORDER BY id DESC LIMIT 1");

                if (rs.next()) {
                    int latestId = rs.getInt("id");
                    orderItemModel.saveOrderItems(latestId, orderDTO.getOrderItems());
                } else {
                    //Something went Wrong
                    throw new Exception("Something went wrongFinding order!!");
                }
            } else {
                throw new Exception("Something went wrong when when inserting order!!");
            }

            conn.commit();
            return true;
        } catch (Exception ex) {
            conn.rollback();
            throw ex;
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
