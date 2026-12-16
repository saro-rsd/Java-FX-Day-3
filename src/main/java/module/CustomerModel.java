package module;

import lombok.*;

@Data
@AllArgsConstructor
@ToString

public class CustomerModel {
    private String cusId;
    private String cusName;
    private String city;
    private double salary;


    public CustomerModel(String id, String name, String city, double salary) {
        this.cusId = id;
        this.cusName = name;
        this.city = city;
        this.salary = salary;
    }
}
