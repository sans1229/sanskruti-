import java.util.*;

class Item {
    int id;
    String name;
    double price;

    Item(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class Canteen {
    private List<Item> menu = new ArrayList<>();
    private Map<Item, Integer> cart = new HashMap<>();

    public Canteen() {
        // Default menu
        menu.add(new Item(1, "Tea", 10));
        menu.add(new Item(2, "Coffee", 15));
        menu.add(new Item(3, "Samosa", 12));
        menu.add(new Item(4, "Sandwich", 35));
    }

    public void showMenu() {
        System.out.println("\n------ CANTEEN MENU ------");
        for (Item item : menu) {
            System.out.println(item.id + ". " + item.name + " - Rs." + item.price);
        }
    }

    public void addToMenu(Scanner sc) {
        System.out.print("Enter item id: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter item name: ");
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        menu.add(new Item(id, name, price));
        System.out.println("Item added successfully!");
    }

    public void addToCart(int id, int qty) {
        for (Item item : menu) {
            if (item.id == id) {
                cart.put(item, cart.getOrDefault(item, 0) + qty);
                System.out.println(qty + " x " + item.name + " added to cart.");
                return;
            }
        }
        System.out.println("Item ID not found!");
    }

    public void generateBill() {
        double total = 0;

        System.out.println("\n------ BILL ------");
        for (Map.Entry<Item, Integer> entry : cart.entrySet()) {
            Item item = entry.getKey();
            int qty = entry.getValue();
            double cost = item.price * qty;

            System.out.println(item.name + " x " + qty + " = Rs." + cost);
            total += cost;
        }
        System.out.println("--------------------");
        System.out.println("TOTAL = Rs." + total);
        System.out.println("--------------------");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Canteen canteen = new Canteen();

        while (true) {
            System.out.println("\n==== CANTEEN MANAGEMENT SYSTEM ====");
            System.out.println("1. View Menu");
            System.out.println("2. Add Item to Menu");
            System.out.println("3. Add to Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    canteen.showMenu();
                    break;

                case 2:
                    canteen.addToMenu(sc);
                    break;

                case 3:
                    System.out.print("Enter item ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    canteen.addToCart(id, qty);
                    break;

                case 4:
                    canteen.generateBill();
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
