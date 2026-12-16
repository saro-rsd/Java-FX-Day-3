package module;

public class CustomerModel {
    private String id;
    private String name;
    private String city;
    private double salary;


    public CustomerModel(String id, String name, String city, double salary) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.salary = salary;
    }

    public CustomerModel(){}

    public void setId(String cusId){
        this.id = cusId;
    }

    public void setName(String cusName){
        this.name = cusName;
    }

    public void setCity(String city){
        this.city = city;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getCity(){
        return city;
    }

    public double getSalary(){
        return salary;
    }

}
