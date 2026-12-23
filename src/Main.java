public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setCategory("Electronics");
        p1.setPrice(450000.0);
        products[0] = p1;

        products[1] = new Product("Computer", "Electronics", 800000.0);

        Product p3 = new Product();
        p3.setName("Notebook");
        p3.setCategory("Stationery");
        p3.setPrice(2400.0);
        products[2] = p3;

        products[3] = new Product("Pen", "Stationery", 240.0);
        products[4] = new Product("T-Shirt", "Cloth", 5000.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}