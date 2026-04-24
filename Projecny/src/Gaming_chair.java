public class Gaming_chair extends Product {
    private String description;

    public Gaming_chair() {
        super();
    }

    public Gaming_chair(int id, String name, double price, String description) {
        super(id, name, price, "Gaming Chair"); // Category set to "Gaming Chair"
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
   /* public String AllGamingChairs(){
       for(Gaming_chair gamingChair:Gaming_chair){
           return gamingChair.toString();
       }
    }*/

    @Override
    public String toString() {
        return super.toString() + " | Description: " + description;
    }
}
