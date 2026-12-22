public class Main {
    public static void main(String[] args) {

        Product[] products = new Product[5];


        products[0] = new Product();
        products[0].setName("Wireless Mouse");
        products[0].setCategory("Accessories");
        products[0].setPrice(12500.0);


        products[1] = new Product("Mechanical Keyboard", "Accessories", 35000.0);


        products[2] = new Product();
        products[2].setName("Coffee Maker");
        products[2].setCategory("Appliances");
        products[2].setPrice(48900.0);


        products[3] = new Product("Running Shoes", "Footwear", 54000.0);


        products[4] = new Product("Desk Lamp", "Home Office", 18000.0);


        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}
