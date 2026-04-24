public abstract class Product implements Discount{

    private int id;
    private String name;
    private double price;
    private String category;//The category of the product (e.g., PC, accessory).
    private static int StockQuantity;
    Product(){

    }
    Product(int id,String name,double price,String category){
        this.category=  category;
        this.id=id;
        this.name=name;
        this.price=price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getStockQuantity() {
        return StockQuantity;
    }

    public static void setStockQuantity(int StockQuantity) {
        Product.StockQuantity = StockQuantity;
    }
    public void updateStockQuantity(){
        Product.StockQuantity++;
    }

    @Override
    public double ApplyDiscount(double discountpercentage){

        if(discountpercentage<0||discountpercentage>100){
            System.out.println("invalid discount");
            return 0;
        }

        else{

            return this.price*=(1-discountpercentage/100);

        }
    }


    @Override
    public String toString() {
        return "Product{" + "id=" + id + ", name=" + name + ", price=" + price + ", category=" + category + '}';
    }


}