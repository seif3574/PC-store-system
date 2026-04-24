public class Component extends Product  {
    private String name;
    //private String type;
    private double price;
    private componenttype type;

    public enum componenttype{
        CPU,GPU,RAM,MOTHERBOARD,STORAGE, POWERSUPPLY, CASE, COOLING
    }

    public Component(){

    }
    public Component(String name, componenttype type, double price){

        this.name = name;
        this.type = type;
        this.price = price;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getType(){
        return name;
    }
    public void setType(componenttype type){
        this.type = type;
    }

    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }

    @Override
    public String toString(){
        return "- " + type + ": "+ name +  ", (" + price + "EGP)";
    }
}
