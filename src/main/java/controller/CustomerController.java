package controller;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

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

    }

}
