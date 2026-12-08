/** Meaningful sample data so the program is ready to demo as soon as it starts. */
public class SampleData {

    public static ProductCatalog createCatalog() {
        ProductCatalog catalog = new ProductCatalog();
        // Added in a mixed ID order on purpose: the list is NOT sorted, so we must sort before binary search
        catalog.addProduct(new Product(105, "Notebook (Pack of 5)", "Stationery", 250.00, 100, 4.1));
        catalog.addProduct(new Product(102, "Mechanical Keyboard", "Electronics", 2800.00, 12, 4.6));
        catalog.addProduct(new Product(109, "Water Bottle", "Home", 350.00, 60, 4.0));
        catalog.addProduct(new Product(101, "Wireless Mouse", "Electronics", 650.00, 25, 4.4));
        catalog.addProduct(new Product(104, "Bluetooth Headphones", "Electronics", 3200.00, 8, 4.5));
        catalog.addProduct(new Product(107, "Backpack", "Fashion", 1500.00, 20, 4.4));
        catalog.addProduct(new Product(111, "Coffee Maker", "Home", 2100.00, 6, 4.5));
        catalog.addProduct(new Product(103, "USB-C Charger", "Electronics", 899.00, 40, 4.2));
        catalog.addProduct(new Product(106, "Gel Pen Set", "Stationery", 120.00, 150, 4.3));
        catalog.addProduct(new Product(108, "Running Shoes", "Fashion", 2500.00, 15, 4.6));
        catalog.addProduct(new Product(110, "Desk Lamp", "Home", 780.00, 18, 4.3));
        catalog.addProduct(new Product(112, "Phone Case", "Electronics", 300.00, 0, 3.9)); // out of stock
        return catalog;
    }

    public static Graph createGraph() {
        Graph graph = new Graph();
        String[] places = {"Warehouse", "Downtown", "Mall", "University", "Market",
                           "Harbor", "Airport", "Park", "Remote Village"};
        for (String place : places) {
            graph.addLocation(place);
        }
        graph.addRoad("Warehouse", "Downtown", 4);
        graph.addRoad("Warehouse", "Mall", 7);
        graph.addRoad("Downtown", "University", 3);
        graph.addRoad("Downtown", "Market", 5);
        graph.addRoad("Mall", "Market", 2);
        graph.addRoad("Mall", "Airport", 9);
        graph.addRoad("University", "Park", 6);
        graph.addRoad("Market", "Harbor", 4);
        graph.addRoad("Harbor", "Airport", 3);
        // "Remote Village" has no roads on purpose, to show how unreachable stops are handled
        return graph;
    }
}
