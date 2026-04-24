public class Accessory extends Product{
    private int id;
    private String type;
    private String name;
    private double price;
    private String brand;

    Accessory(int id,String type,String name, double price,String brand){
        this.id=id;
        this.type=type;
        this.name=name;
        this.price=price;
        this.brand=brand;

    }

    public enum AccessoryType {
        MOUSE(1, "Logitech G502", 1000.00, "Logitech"),
        KEYBOARD(2, "Razer BlackWidow", 2000.00, "Razer"),
        HEADPHONES(3, "Sony WH-1000XM4", 4000.00, "Sony"),
        HEADSET(4, "HyperX Cloud II", 1500.00, "HyperX"),
        MICROPHONE(5, "Blue Yeti", 2500.00, "Blue"),
        MOUSEPAD(6, "SteelSeries QcK", 300.00, "SteelSeries"),
        MONITOR(7, "Dell Ultrasharp U2723QE", 8000.00, "Dell");

        public int id;
        public String name;
        public double price;
        public String brand;

        AccessoryType(int id, String name, double price, String brand) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.brand = brand;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public String getBrand() {
            return brand;
        }

        public Accessory toAccessory() {
            return null;
        }
    }

    public Accessory(){

    }

    public int getId() {
        return id;
    }


    public String getBrands() {
        return brand;
    }

    public void setBrands(String brands) {
        this.brand = brands;
    }

    //method to return all accessories
    public static void getAllAccessories(){
        StringBuilder allAccessories= new StringBuilder();
        for(AccessoryType accessoryType:AccessoryType.values()){
            allAccessories.append(accessoryType.toString()).append("\n");
        }
    }

    @Override
    public String toString() {
        return "Accessory{"+ super.toString()+ ", brands=" + brand + '}';
    }

}