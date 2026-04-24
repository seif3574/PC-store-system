public class Employee {
    private String name;
    private int Id;
    private double salary;
    private String email;
    private String phone;
    private String address;

    public Employee() {
        //Default Constructor
    }
    public Employee(String name, int Id, double salary, String email, String phone, String address) {
        this.name = name;
        this.Id = Id;
        this.salary = salary;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }
    //Getters and Setters for the Employee entities

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    public int getId() {
        return Id;
    }
    public void setId(int Id) {
        this.Id = Id;
    }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }


    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }


    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }


    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }



}
