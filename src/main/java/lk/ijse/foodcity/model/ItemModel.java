package lk.ijse.foodcity.model;

import lk.ijse.foodcity.dto.ItemDTO;
import lk.ijse.foodcity.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemModel {
    public boolean saveItem(ItemDTO itemDTO) throws SQLException {
        boolean result = CrudUtil.execute("INSERT INTO item (name,qty,unit_price) VALUES (?,?,?)",
                itemDTO.getName(),
                itemDTO.getQty(),
                itemDTO.getPrice()
        );

        return result;
    }

    public ItemDTO searchItem(String id) throws SQLException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM item WHERE id LIKE ?", id);

        if (rst.next()) {
            int itemId = rst.getInt("id");
            String name = rst.getString("name");
            int qty = rst.getInt("qty");
            double price = rst.getInt("unit_price");

            return new ItemDTO(itemId, name, price, qty);
        }
        return null;
    }

    public List<String> getAllItemIds() throws SQLException {
        ResultSet rs = CrudUtil.execute("SELECT id FROM item");
        List<String> itemIdList = new ArrayList<>();

        while (rs.next()) {
            itemIdList.add(rs.getString("id"));
        }

        return itemIdList;
    }

    public boolean deleteCustomer(String id) throws SQLException {
        boolean result = CrudUtil.execute(
                "DELETE FROM item WHERE id LIKE ?",
                id
        );

        return result;

    }

    public boolean decreaseItemQty(int itemId, int qty) throws SQLException {
        return CrudUtil.execute("UPDATE item SET qty = qty - ? WHERE id =?",
                qty,
                itemId
        );
    }
}
