import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*      UML Diagram         |
         RASY_Gaming_Store  |
                            |
                            |*/
//make a list of customers to add the info the customer data entered in a list to store the points in it for the next purchase
//sheel el 7eta el method bta3et el pointsystem mn el loop w 5aleha btzhar bs fel a5er lama t5alas shopping "shopping = false;"
//a5aleh ye5rog mnel store lama ydos exit
public class Main {
    public static void main(String[] args) {
        //                                              Data for the products that will be then available in a file that we will add later

        Scanner sc = new Scanner(System.in);
        Wire.wiretype selectedWire = null;  // Variable to store the selected wire
        Accessory selectedAccessory=null;
        List<Component> cpuList = new ArrayList<>();
        Gaming_chair chair1 = new Gaming_chair(1, "DXRacer Formula Series", 3500.00, "Ergonomic design with adjustable armrests and lumbar support.");
        Gaming_chair chair2 = new Gaming_chair(2, "Secretlab TITAN Evo", 4500.00, "High-density foam with full recline and memory foam head pillow.");
        Gaming_chair chair3 = new Gaming_chair(3, "Razer Iskur", 4000.00, "Unique lumbar support system and high-quality PU leather.");
        Gaming_chair chair4 = new Gaming_chair(4, "Cougar Explore S", 3000.00, "Steel frame with breathable PVC leather cover.");
        Gaming_chair chair5 = new Gaming_chair(5, "Noblechairs Hero", 5000.00, "Premium materials with adjustable lumbar support and wide seat base.");


        cpuList.add(new Component("Intel i9", Component.componenttype.CPU, 7000));
        cpuList.add(new Component("AMD Ryzen 9", Component.componenttype.CPU, 6500));

        List<Component> gpuList = new ArrayList<>();
        gpuList.add(new Component("NVIDIA RTX 3080", Component.componenttype.GPU, 12000));
        gpuList.add(new Component("AMD Radeon RX 6800", Component.componenttype.GPU, 11000));

        List<Component> ramList = new ArrayList<>();
        ramList.add(new Component("Corsair Vengeance 16GB", Component.componenttype.RAM, 2000));
        ramList.add(new Component("G.SKILL Ripjaws 32GB", Component.componenttype.RAM, 3500));

        List<Component> storageList = new ArrayList<>();
        storageList.add(new Component("Samsung 970 EVO 1TB SSD", Component.componenttype.STORAGE, 2500));
        storageList.add(new Component("Western Digital 2TB HDD", Component.componenttype.STORAGE, 1500));

        List<Component> psuList = new ArrayList<>();
        psuList.add(new Component("Corsair RM850x 850W", Component.componenttype.POWERSUPPLY, 1800));
        psuList.add(new Component("EVGA SuperNOVA 750W", Component.componenttype.POWERSUPPLY, 1600));

        List<Component> caseList = new ArrayList<>();
        caseList.add(new Component("NZXT H510", Component.componenttype.CASE, 2000));
        caseList.add(new Component("Fractal Design Meshify C", Component.componenttype.CASE, 1800));

        List<Component> coolingList = new ArrayList<>();
        coolingList.add(new Component("Cooler Master Hyper 212", Component.componenttype.COOLING, 1000));
        coolingList.add(new Component("NZXT Kraken X63", Component.componenttype.COOLING, 3000));




        System.out.println("\n\n\t\t\t\t\t\t\t\t\t\tWelcome to RASY Hardware store!\n");

        //loop for new customers after a customer has completed his/her shopping

        Boolean newcustomer = true;
    while (newcustomer) {
        System.out.println("\nPlease Provide Your Name and Email to complete your registration ");
        System.out.println("\nName:");//making the Customer enter his/her name
        String name = sc.nextLine();

        //Customer entering the Contact info
        System.out.println("Phone Number");//Customer entering his/her phone number
        String phone = sc.nextLine();

        System.out.println("email:");//Customer entering his/her email
        String mail = sc.nextLine();

        System.out.println("address:");//Customer entering his/her Address
        String address = sc.nextLine();
        //creating a new customer instance to store the info in it
        Customer customer= new Customer(name,phone,mail,address,new ArrayList<Order>());
        //creating a new order instance to store the order details in it for that customer
        List<Product> productList = new ArrayList<>();
        Order order = new Order("ORD" + (customer.orderHistory.size() + 1), customer, productList , 0);

        //the customer start the shopping experience from here
        boolean shopping = true;
        while (shopping) {

//n5ale awel mayd5ol ye2olo y7aded hwa customer 2w employee wlw employee y2olo yda5al pass 3shan net2aked w 3la 7sab el answer yed5alo 3la el switch el b3daha lw msln customer fa hay5aleh yero7 3la el main menu w ye5tar ya ye3mel shopping ya ye3mel check 3la el order status bta3o ya cancel el order ya ye3mel exit
//wlw msln employee fa mmkn ye3mel add employee, product 2w add l2y 7aga hwa 3aizha b2a fel system 3la 7sab el methods el 3andna

            System.out.println("\tMain Menu\t\t\t");
            System.out.println("- 1 for creating a PC Build \n- 2 for wires \n- 3 for Components\n- 4 for Accessories\n-5 for Gaming Chairs\n-6check order status\n-7 for cancel order\n-8 to exit");

            int choice = sc.nextInt();
            switch (choice) {
                //create a pc build
                case 1: {
                    boolean adding = true;
                    System.out.println("\t\t\tLets start building your custom PC Build!\n");
                    System.out.println("Enter a name for your Build:");
                    String buildname = sc.next();
                    PCBuilds pcBuild = new PCBuilds("Custom PC Build", 101, 123, "Custom Build", 0.0, "PCBuilds");
                    //System.out.println("\n\t\t\tenter the components u want to get in your PC build\n");
                    while (adding) {
                        System.out.println("\t\t\tEnter value from the below to Choose From Components:");
                        System.out.println("1 for  CPUs");
                        System.out.println("2 for GPUs");
                        System.out.println("3 for  RAMs");
                        System.out.println("4 for  Storage");
                        System.out.println("5 for Power Supplies");
                        System.out.println("6 for  Cases");
                        System.out.println("7 for Coolers");
                        System.out.println("8 for finishing your build and return to the shopping experience");
                        int componentChoice = sc.nextInt();
                        switch (componentChoice) {
                            case 1:
                                System.out.println("Available CPUs:");
                                for (int i = 0; i < cpuList.size(); i++) {
                                    System.out.println((i + 1) + ". " + cpuList.get(i).getName() + " Price:" + cpuList.get(i).getPrice() + " EGP");
                                }
                                System.out.println("Select a CPU by number:");
                                int cpuChoice = sc.nextInt();
                                sc.nextLine(); //this makes sure there won't be any errors in the run
                                pcBuild.addComponent(cpuList.get(cpuChoice - 1));
                                break;
                            case 2:  // GPU
                                System.out.println("Available GPUs:");
                                for (int i = 0; i < gpuList.size(); i++) {
                                    System.out.println((i + 1) + ". " + gpuList.get(i).getName() + " - " + gpuList.get(i).getPrice() + " EGP");
                                }
                                System.out.println("Select a GPU by number:");
                                int gpuChoice = sc.nextInt();
                                sc.nextLine();
                                pcBuild.addComponent(gpuList.get(gpuChoice - 1));
                                break;
                            case 3:  // RAM
                                System.out.println("Available RAM:");
                                for (int i = 0; i < ramList.size(); i++) {
                                    System.out.println((i + 1) + ". " + ramList.get(i).getName() + " - " + ramList.get(i).getPrice() + " EGP");
                                }
                                System.out.println("Select a RAM by number:");
                                int ramChoice = sc.nextInt();
                                sc.nextLine();
                                pcBuild.addComponent(ramList.get(ramChoice - 1));
                                break;

                            case 4:  // Storage
                                System.out.println("Available Storage:");
                                for (int i = 0; i < storageList.size(); i++) {
                                    System.out.println((i + 1) + ". " + storageList.get(i).getName() + " - " + storageList.get(i).getPrice() + " EGP");
                                }
                                System.out.println("Select a Storage by number:");
                                int storageChoice = sc.nextInt();
                                sc.nextLine();
                                pcBuild.addComponent(storageList.get(storageChoice - 1));
                                break;

                            case 5:  // Power Supply
                                System.out.println("Available Power Supplies:");
                                for (int i = 0; i < psuList.size(); i++) {
                                    System.out.println((i + 1) + ". " + psuList.get(i).getName() + " - " + psuList.get(i).getPrice() + " EGP");
                                }
                                System.out.println("Select a Power Supply by number:");
                                int psuChoice = sc.nextInt();
                                sc.nextLine();
                                pcBuild.addComponent(psuList.get(psuChoice - 1));
                                break;

                            case 6:  // Case
                                System.out.println("Available Cases:");
                                for (int i = 0; i < caseList.size(); i++) {
                                    System.out.println((i + 1) + ". " + caseList.get(i).getName() + " - " + caseList.get(i).getPrice() + " EGP");
                                }
                                System.out.println("Select a Case by number:");
                                int caseChoice = sc.nextInt();
                                sc.nextLine();
                                pcBuild.addComponent(caseList.get(caseChoice - 1));
                                break;

                            case 7:  // Cooling
                                System.out.println("Available Cooling:");
                                for (int i = 0; i < coolingList.size(); i++) {
                                    System.out.println((i + 1) + ". " + coolingList.get(i).getName() + " - " + coolingList.get(i).getPrice() + " EGP");
                                }
                                System.out.println("Select a Cooling by number:");
                                int coolingChoice = sc.nextInt();
                                sc.nextLine();
                                pcBuild.addComponent(coolingList.get(coolingChoice - 1));
                                break;

                            case 8:  // Finish the build
                                adding = false;
                                break;

                            default:
                                System.out.println("Invalid selection. Please try again.");

                        }

                        //adding all the pc build components to the order
                        productList.addAll(pcBuild.getComponents());
                    }
                    //Executing the user's custom pc build details
                    System.out.println("lets see what you've got in your amazing build!");
                    System.out.println(pcBuild);


                    break;
                }

                case 2:
                    System.out.println("Available Wires");
                    Wire.availablewiretype();
                    String wire = sc.next().toUpperCase();

                    // Create wire object based on user's input
                    switch (wire) {
                        case "HDMI":
                            selectedWire = Wire.wiretype.HDMI;
                            System.out.println("HDMI is selected");

                            break;
                        case "VGA":
                            selectedWire = Wire.wiretype.VGA;
                            System.out.println("VGA is selected");
                            break;
                        case "DISPLAYPORT":
                            selectedWire =Wire.wiretype.Displayport;
                            System.out.println("Displayport is selected");
                            break;
                        default:
                            System.out.println("Invalid wire type selected.");
                            break;
                    }//add the selected wire into the list of products
                    productList.add(selectedWire.toWire());

                case 3:
                    System.out.println("Available accessories");
                    Accessory.getAllAccessories();
                    System.out.println("type the id of the accesssory you want: ");
                    int  accessoryid = sc.nextInt();

                    switch (accessoryid) {
                            case 1 :
                            selectedAccessory= Accessory.AccessoryType.MOUSE.toAccessory();
                            break;

                            case 2 :
                            selectedAccessory= Accessory.AccessoryType.KEYBOARD.toAccessory();
                            break;

                            case 3 :
                            selectedAccessory= Accessory.AccessoryType.HEADPHONES.toAccessory();
                            break;

                            case 4 :
                            selectedAccessory= Accessory.AccessoryType.HEADSET.toAccessory();
                            break;

                            case 5 : selectedAccessory = Accessory.AccessoryType.MICROPHONE.toAccessory();
                            break;

                            case 6 :
                                selectedAccessory = Accessory.AccessoryType.MOUSEPAD.toAccessory();
                                break;

                             case 7 :
                                selectedAccessory = Accessory.AccessoryType.MONITOR.toAccessory();
                                    break;
                    }
                    productList.add(selectedAccessory);

                          /*  case 4:
                                System.out.println("Available Gaming Chairs");
                                System.out.println("1. DXRacer Formula Series");
                                System.out.println("2. Secretlab TITAN Evo");
                                System.out.println("3. Razer Iskur");
                                System.out.println("4. Cougar Explore S");
                                System.out.println("5. Noblechairs Hero");
                                int chairid = sc.nextInt();
                                switch (chairid) {
                                    case 1:

                                }*/

                }


            }


        }

    }
}