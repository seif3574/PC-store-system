import java.util.ArrayList;
import java.util.List;

public class Store {
    private String storeName;
    private String Location;
    private List<Product>products;
    private List<Employee>employees;
    public  Store(){

    }

    public Store(String storeName, String Location) {
        this.storeName = storeName;
        this.Location = Location;
        this.products=new ArrayList<>();
        this.products=new ArrayList<>();

    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }
    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String Location) {
        this.Location = Location;
    }

    public void AddProduct(Product p){
        if(products.contains(p)){
            System.out.println("The product is already added");
        }else{
            products.add(p);
            System.out.println("product is added");
        }

    }


    public void RemoveProduct(Product p){
        if(products.contains(p)){
            products.remove(p);
            System.out.println("product is removed");

        }else{

            System.out.println("product is already removed");

        }


    }

    public Product SearchProduct(String pname){
        for(int i=0;i<products.size();i++){
            Product p=products.get(i);
            if(p.getName().equals(pname)){

                System.out.println("product is found");
                return p;
            }
        }


        return null;
    }
}
