import java.util.ArrayList;
import java.util.List;

public class PCBuilds extends Product {
private String BuildName;
private int Buildid;
private double Total_BuildPrice;
private List<Component> components;

public PCBuilds(String BuildName, int Buildid,int id,String name,double price,String category) {
    super( id, name, price, category);
    id =Buildid;
    name=BuildName;
    price=Total_BuildPrice;
    category ="pcbuilds";
    this.BuildName = BuildName;
    this.Buildid = Buildid;
    this.components = new ArrayList<Component>();
    this.Total_BuildPrice =0.0;
    }
    //method to add a component to the Build
    public void addComponent(Component component) {
    this.components.add(component);
    this.Total_BuildPrice += component.getPrice();
    }
    //method to remove a component from the build
    public void removeComponent(Component component) {
    if (this.components.contains(component)) {
        this.components.remove(component);
        this.Total_BuildPrice -= component.getPrice();
        System.out.println("Component " + component.getName() + " removed");
        }
    else System.out.println("Component not found");

    }
    //Views Total_BuildPrice
    public double ViewTotalPrice() {
    return this.Total_BuildPrice;
    }
    //mmkn hena azawed method btshoof lw el components compatible wla l2



    //setters and getters
    public String getBuildName() {
    return BuildName;
    }
    public void setBuildName(String BuildName) {
    this.BuildName = BuildName;
    }

    public int getBuildid() {
    return Buildid;
    }
    public void setBuildid(int Buildid) {
    this.Buildid = Buildid;
    }

    public List<Component> getComponents() {
    return components;
    }
    public void setComponents(List<Component> components) {
    this.components = components;
    }
    //super.getPrice()=this.Total_BuildPrice;
    //method to apply the discount for a certain product only
    @Override
    public double ApplyDiscount(double discountpercentage) {
        double dicountedprice;
        if(discountpercentage<0||discountpercentage>100){//making sure that the discountpercentage is valid
            System.out.println("invalid discount");
            return 0;
        }

        else{

            return dicountedprice= this.Total_BuildPrice*(1-discountpercentage/100);

        }
}
    //tostring to print the details of the build including the total price
    public String toString() {
        StringBuilder details = new StringBuilder();
        details.append("Category: ").append(super.getCategory())
                .append("\nBuild Name: ").append(super.getName())
                .append("\nBuild ID: ").append(super.getId())
                .append("\nComponents:\n");
        for (Component component : components) {
            details.append("- ").append(component).append("\n");
        }
        details.append("Total Build Price: ").append(ViewTotalPrice()).append(" EGP");
        return details.toString();
    }

}


