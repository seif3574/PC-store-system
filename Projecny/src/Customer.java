import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.lang.String;
import java.util.Objects;
import java.util.Scanner;

public class Customer {

    private String name;
    private String phone;
    private String email;
    private String address;
    public  List<Order>orderHistory;
    public static int totalpoints;

    public Customer(String name,String phone, String email, String address, List<Order> orderHistory) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.orderHistory = new ArrayList<>();

    }

    public List<Order> getOrderHistory() {
        return orderHistory;
    }
    public void setOrderHistory(List<Order> orderHistory) {
        this.orderHistory = orderHistory;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    public void placeorder(Order o){
        if(o==null){
            System.out.println("order is unavailable");
            return; //stop method
        }
        for (Order order : orderHistory) {
            if (Objects.equals(order.getOrderid(), o.getOrderid())) {
                System.out.println("Order with ID " + o.getOrderid() + " already exists");

                return;
            }

        }

        //asking the customer if he/she wants to use the points to get the discount for this order
        System.out.println("Do you want to use your points to get a discount? (y/n)");
        Scanner sc=new Scanner(System.in);
        char response = sc.next().toUpperCase().charAt(0);//takes the first character the user inputs even if the user types yes,no,yeah,non,etc. it takes the first character as the response only
        if (response == 'Y') {

            Order.setTotalPrice(Customer.pointssystem(Order.getTotalPrice()));
        }

        orderHistory.add(o);
        System.out.println("\t\t\tYour order has been added successfully!");
        System.out.println("\n\t\t\tThanks for trusting RASY, Have a nice day");

    }


    public void cancelOrder(int o_id){
        boolean id_found=false;
        for(int i=0;i<orderHistory.size();i++){
            if(orderHistory.get(i).getOrderid().equals(o_id)){
                id_found=true;
                orderHistory.remove(i);
                System.out.println("order is canceled");
                break;// stop after removing

            }

        }
        if(!id_found){

            System.out.println("order not found");
        }

    }

    public void viewOrderHistory(){
        if(orderHistory.isEmpty()){
            System.out.println("no orders found");

        }else{
            System.out.println("Order History :");
            for (Order o : orderHistory) {
                System.out.println(o.toString());
            }

        }

    }
    public static double pointssystem(double totalPrice) {
        final int POINTS_PER_DISCOUNT = 100;
        final int DISCOUNT_VALUE = 1;       // Discount value per unit
        int points = (int) (Order.getTotalPrice() / 100);  //calculating the points from the last order's price
        totalpoints += points;//adding the points calculated to the total points of the customers
        System.out.println("You have " + totalpoints + " points");
        //5ale kol 1000 point b 10 geneh msln

            if (totalpoints < POINTS_PER_DISCOUNT) {
                System.out.println("Not enough points, to get a discount the minimum required is " + POINTS_PER_DISCOUNT + " point");
                // Insufficient points
            } else {// Calculate total discount
                return ((double) totalpoints / POINTS_PER_DISCOUNT) * DISCOUNT_VALUE;

            }
        totalPrice-=DISCOUNT_VALUE;

    return totalPrice;
    }

}