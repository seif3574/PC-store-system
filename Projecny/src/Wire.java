public class Wire extends Product {
 private wiretype type;
 private double price ;
 private int Hzsupport;

 public Wire(wiretype type,double price, int Hzsupport){
     this.type = type;
     this.price = price;
     this.Hzsupport = Hzsupport;
 }

    public enum wiretype {
        HDMI(200.00,120),
        VGA(100.00,30),
        Displayport(150.00,60);
        double price;
        int  Hzsupport;
        wiretype(double price,int Hzsupport){
            this.price=price;
            this.Hzsupport=Hzsupport;
        }
        public double getPrice(){
            return price;
        }
        public int getHzsupport(){
            return Hzsupport;
        }
        public Wire toWire(){
            return null;
        }

    }
    public void setType(wiretype type){
     this.type = type;
    }
 public wiretype getType(){
     return type;
 }

 public void setPrice(double price){
     this.price = price;
 }
 public double getPrice(){
     return price;
 }

 public void setHzsupport(int Hzsupport){
     this.Hzsupport = Hzsupport;
 }
 public int getHzsupport(){
     return Hzsupport;
 }
 @Override
    public String toString(){
     return "Type : "+ type + "Wire Price = " + price + "EGP " + "Supports " + Hzsupport + "HZ";
 }
 public static void availablewiretype(){
     for (wiretype type:wiretype.values()){
     System.out.println("Type" + type+", Price" + type.getPrice()+"EGP ,Hzsupport " + type.getHzsupport()+" HZ" );
    }
 }

}