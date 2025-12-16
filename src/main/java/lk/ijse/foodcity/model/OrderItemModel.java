package lk.ijse.foodcity.model;

import lk.ijse.foodcity.dto.OrderItemDTO;
import lk.ijse.foodcity.util.CrudUtil;

import java.util.List;

public class OrderItemModel {
    private final ItemModel itemModel = new ItemModel();

    public boolean saveOrderItems(int orderId, List<OrderItemDTO> orderItemList) throws Exception {
        for (OrderItemDTO orderItemDTO : orderItemList) {
            if (CrudUtil.execute(
                    "INSERT INTO order_item (order_id,item_id,qty,price) VALUES (?,?,?,?)",
                    orderId,
                    orderItemDTO.getItemId(),
                    orderItemDTO.getQty(),
                    orderItemDTO.getPrice()
            )) {
                //(int itemId, int qty)
                if (!itemModel.decreaseItemQty(
                        orderItemDTO.getItemId(),
                        orderItemDTO.getQty()
                )) {
                    //Something went wrong
                    throw new Exception("Something went wrong when decreasing qty!!");
                }

            } else {
                //Something went wrong
                throw new Exception("Something went wrong when inserting data into order Items!!");
            }
        }
        return true;
    }
}
