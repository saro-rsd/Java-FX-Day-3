package controller;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import module.CustomerModel;

import javax.xml.transform.Result;
import java.sql.*;
import java.util.ArrayList;

public class CustomerController {

    @FXML
    private JFXButton btnAdd;

    @FXML
    private JFXButton btnReload;

    @FXML
    private TableColumn colCustomerCity;

    @FXML
    private TableColumn colCustomerSalary;

    @FXML
    private TableColumn colCustormerId;

    @FXML
    private TableColumn colCustormerName;

    @FXML
    private TableView tblCustomerView;

    @FXML
    private JFXTextField txtCity;

    @FXML
    private JFXTextField txtId;

    @FXML
    private JFXTextField txtName;

    @FXML
    private JFXTextField txtSalary;

    @FXML
    void btnAddOnAction(ActionEvent event) {

    }

    @FXML
    void btnReloadOnAction(ActionEvent event) {
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql//localhost:3306/ThogKade", "root", "12345");
            ResultSet resultSet = connection.createStatement().executeQuery("select * from customer");
            ArrayList <CustomerModel> customerList = new ArrayList();

            while (resultSet.next()) {
                customerList.add(
                        new CustomerModel(
                                resultSet.getString("id"),
                                resultSet.getString("name"),
                                resultSet.getString("city"),
                                resultSet.getDouble("salary")
                        )
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
