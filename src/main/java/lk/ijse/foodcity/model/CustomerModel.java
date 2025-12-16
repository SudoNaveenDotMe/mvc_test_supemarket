package lk.ijse.foodcity.model;

import lk.ijse.foodcity.db.DBConnection;
import lk.ijse.foodcity.dto.CustomerDTO;
import lk.ijse.foodcity.util.CrudUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerModel {

    public boolean saveCustomer(CustomerDTO customerDTO) throws SQLException {
        /*Connection conn = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO customer (name,address,salary) VALUES(?,?,?)";

        PreparedStatement ptsm = conn.prepareStatement(sql);
        ptsm.setString(1, customerDTO.getName());
        ptsm.setString(2, customerDTO.getAddress());
        ptsm.setDouble(3, customerDTO.getSalary());

        int result = ptsm.executeUpdate();

        return result > 0;*/

        boolean result = CrudUtil.execute(
                "INSERT INTO customer (name,address,salary) VALUES(?,?,?)",
                customerDTO.getName(),
                customerDTO.getAddress(),
                customerDTO.getSalary()
        );

        return result;
    }

    public boolean updateCustomer(CustomerDTO customerDTO) throws SQLException {
        /*Connection conn = DBConnection.getInstance().getConnection();
        String sql = "UPDATE customer SET name =? , salary=?, address = ? WHERE id LIKE ?";

        PreparedStatement ptsm = conn.prepareStatement(sql);
        ptsm.setString(1, customerDTO.getName());
        ptsm.setString(2, Double.toString(customerDTO.getSalary()));
        ptsm.setString(3, customerDTO.getAddress());
        ptsm.setInt(4, customerDTO.getId());

        int result = ptsm.executeUpdate();

        return result > 0;*/

        boolean result = CrudUtil.execute(
                "UPDATE customer SET name =? , salary=?, address = ? WHERE id LIKE ?",
                customerDTO.getName(),
                customerDTO.getAddress(),
                customerDTO.getSalary(),
                customerDTO.getId()
        );

        return result;
    }

    public boolean deleteCustomer(String id) throws SQLException {
        /*Connection conn = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM customer WHERE id LIKE ?";

        PreparedStatement ptsm = conn.prepareStatement(sql);
        ptsm.setInt(1, Integer.parseInt(id));

        int result = ptsm.executeUpdate();

        return result > 0;*/
        boolean result = CrudUtil.execute(
                "DELETE FROM customer WHERE id LIKE ?",
                id
        );

        return result;

    }

    public CustomerDTO searchCustomer(String id) throws SQLException {
        /*Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM customer WHERE id LIKE ?";

        PreparedStatement ptsm = conn.prepareStatement(sql);
        ptsm.setInt(1, Integer.parseInt(id));

        ResultSet result = ptsm.executeQuery();*/

        ResultSet result = CrudUtil.execute("SELECT * FROM customer WHERE id LIKE ?", id);

        if (result.next()) {
            int cusId = result.getInt("id");
            String name = result.getString("name");
            String address = result.getString("address");
            double salary = result.getDouble("salary");

            return new CustomerDTO(cusId, name, address, salary);
        }
        return null;
    }

    public List<CustomerDTO> getCustomers() throws SQLException {
        Connection conn = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM customer";

        PreparedStatement ptsm = conn.prepareStatement(sql);
        ResultSet resultSet = ptsm.executeQuery();

        List<CustomerDTO> customerDTOList = new ArrayList<>();

        while (resultSet.next()) {
            CustomerDTO customerDTO = new CustomerDTO(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getString("address"),
                    resultSet.getDouble("salary")
            );
            customerDTOList.add(customerDTO);
        }
        return customerDTOList;
    }

    public List<String> getAllCustomerIds() throws SQLException {

        ResultSet rs = CrudUtil.execute("SELECT id FROM customer");

        List<String> customerIdList = new ArrayList<>();

        while(rs.next()) {
            String id = rs.getString("id");
            customerIdList.add(id);
        }

        return customerIdList;

    }
}
