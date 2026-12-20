import java.util.ArrayList;
import java.util.Scanner;

public class ECommercePortal {
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String PURPLE = "\u001B[35m";
    public static final String BOLD = "\u001B[1m";

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Product> catalog = new ArrayList<>();
    static ArrayList<Product> cart = new ArrayList<>();
    static ArrayList<Integer> qty = new ArrayList<>();
    static ArrayList<Order> orderHistory = new ArrayList<>();
    static ArrayList<String> coupons = new ArrayList<>();
    static ArrayList<User> users = new ArrayList<>();
    static User currentUser = null;

    static class Product {
        private String name;
        private String category;
        private double price;
        private int stock;
        private double rating;
        private int reviewCount;

        Product(String name, String category, double price, int stock) {
            this.name = name;
            this.category = category;
            this.price = price;
            this.stock = stock;
            this.rating = 4.5;
            this.reviewCount = 10;
        }

        String getName() {
            return name;
        }

        void setName(String name) {
            this.name = name;
        }

        String getCategory() {
            return category;
        }

        void setCategory(String category) {
            this.category = category;
        }

        double getPrice() {
            return price;
        }

        void setPrice(double price) {
            this.price = price;
        }

        int getStock() {
            return stock;
        }

        void setStock(int stock) {
            this.stock = stock;
        }

        double getRating() {
            return rating;
        }

        void setRating(double rating) {
            this.rating = rating;
        }

        int getReviewCount() {
            return reviewCount;
        }

        void setReviewCount(int reviewCount) {
            this.reviewCount = reviewCount;
        }
    }

    static class User {
        private String username;
        private String password;
        private String email;
        private String phone;
        private double walletBalance;
        private boolean isAdmin;

        User(String username, String password, String email, String phone, double walletBalance, boolean isAdmin) {
            this.username = username;
            this.password = password;
            this.email = email;
            this.phone = phone;
            this.walletBalance = walletBalance;
            this.isAdmin = isAdmin;
        }

        String getUsername() {
            return username;
        }

        String getPassword() {
            return password;
        }

        String getEmail() {
            return email;
        }

        String getPhone() {
            return phone;
        }

        double getWalletBalance() {
            return walletBalance;
        }

        void setWalletBalance(double walletBalance) {
            this.walletBalance = walletBalance;
        }

        boolean isAdmin() {
            return isAdmin;
        }
    }

    static class Order {
        private int orderId;
        private ArrayList<Product> items;
        private ArrayList<Integer> quantities;
        private double totalAmount;
        private String orderDate;
        private String status;

        Order(int orderId, ArrayList<Product> items, ArrayList<Integer> quantities, double totalAmount, String orderDate, String status) {
            this.orderId = orderId;
            this.items = new ArrayList<>(items);
            this.quantities = new ArrayList<>(quantities);
            this.totalAmount = totalAmount;
            this.orderDate = orderDate;
            this.status = status;
        }

        int getOrderId() {
            return orderId;
        }

        ArrayList<Product> getItems() {
            return items;
        }

        ArrayList<Integer> getQuantities() {
            return quantities;
        }

        double getTotalAmount() {
            return totalAmount;
        }

        String getOrderDate() {
            return orderDate;
        }

        String getStatus() {
            return status;
        }

        void setStatus(String status) {
            this.status = status;
        }
    }

    static void initializeSystemData() {
        catalog.add(new Product("Laptop", "Electronics", 55000, 10));
        catalog.add(new Product("Smartphone", "Electronics", 25000, 15));
        catalog.add(new Product("Headphones", "Electronics", 2000, 25));
        catalog.add(new Product("Keyboard", "Accessories", 1200, 20));
        catalog.add(new Product("Mouse", "Accessories", 800, 30));
        catalog.add(new Product("T-Shirt", "Clothing", 700, 40));
        catalog.add(new Product("Jeans", "Clothing", 1800, 20));
        catalog.add(new Product("Shoes", "Footwear", 2500, 15));
        catalog.add(new Product("Watch", "Accessories", 3500, 12));
        catalog.add(new Product("Backpack", "Bags", 1500, 18));
        catalog.add(new Product("Tablet", "Electronics", 18000, 8));
        catalog.add(new Product("Monitor", "Electronics", 12000, 10));
        catalog.add(new Product("Jacket", "Clothing", 3000, 14));
        catalog.add(new Product("Sunglasses", "Accessories", 1200, 22));
        catalog.add(new Product("Water Bottle", "Accessories", 500, 50));

        coupons.add("WELCOME10");
        coupons.add("SAVE20");
        coupons.add("MEGA50");

        users.add(new User("admin", "admin123", "admin@portal.com", "9876543210", 10000.0, true));
        users.add(new User("john", "john123", "john@gmail.com", "9123456789", 5000.0, false));
    }

    static void printAuthMenu() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println(CYAN + BOLD + "  ╔════════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                            ║");
        System.out.println("  ║                E-COMMERCE PORTAL AUTHENTICATION            ║");
        System.out.println("  ║                                                            ║");
        System.out.println("  ╚════════════════════════════════════════════════════════════╝" + RESET);
        System.out.println(PURPLE + BOLD + "\n   ===================== AUTHENTICATION ====================" + RESET);
        System.out.println(GREEN + "     [1]" + RESET + " Login to Existing Account");
        System.out.println(GREEN + "     [2]" + RESET + " Register New Consumer Account");
        System.out.println(GREEN + "     [3]" + RESET + " Exit Application");
        System.out.println(PURPLE + BOLD + "   =======================================================" + RESET);
    }

    static void loginUser() {
        System.out.print(BOLD + "\n   Enter Username: " + RESET);
        String username = sc.nextLine().trim();
        System.out.print(BOLD + "   Enter Password: " + RESET);
        String password = sc.nextLine().trim();

        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                currentUser = u;
                System.out.println(GREEN + "\n   [OK] Login Successful. Welcome, " + u.getUsername() + (" (" + (u.isAdmin() ? "Seller/Admin" : "Consumer") + ")") + RESET);
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return;
            }
        }
        System.out.println(YELLOW + "\n   [!] Invalid Credentials. Please try again." + RESET);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void registerUser() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println(CYAN + BOLD + "  ╔════════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                            ║");
        System.out.println("  ║                 E-COMMERCE PORTAL SIGNUP                   ║");
        System.out.println("  ║                                                            ║");
        System.out.println("  ╚════════════════════════════════════════════════════════════╝" + RESET);
        
        System.out.print(BOLD + "\n   Enter New Username: " + RESET);
        String username = sc.nextLine().trim();
        if (username.isEmpty()) {
            System.out.println(YELLOW + "   [!] Username cannot be empty." + RESET);
            try { Thread.sleep(1500); } catch (InterruptedException e) {}
            return;
        }
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                System.out.println(YELLOW + "   [!] Username already exists. Choose another." + RESET);
                try { Thread.sleep(1500); } catch (InterruptedException e) {}
                return;
            }
        }
        System.out.print(BOLD + "   Enter Password: " + RESET);
        String password = sc.nextLine().trim();
        System.out.print(BOLD + "   Enter Email: " + RESET);
        String email = sc.nextLine().trim();
        System.out.print(BOLD + "   Enter Phone: " + RESET);
        String phone = sc.nextLine().trim();

        users.add(new User(username, password, email, phone, 5000.0, false));
        System.out.println(GREEN + "   [OK] Registration Successful. You can now log in." + RESET);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void browseCatalog() {
        if (catalog.isEmpty()) {
            System.out.println(YELLOW + "   [!] No products available in the catalog." + RESET);
            return;
        }
        System.out.println(CYAN + BOLD + "\n   ================ PRODUCT CATALOG ================" + RESET);
        System.out.printf(BOLD + "   %-5s %-22s %-18s %-12s %-8s %-8s\n" + RESET,
                "No.", "Product Name", "Category", "Price", "Stock", "Rating");
        System.out.println("   -----------------------------------------------------------------------");
        for (int i = 0; i < catalog.size(); i++) {
            Product p = catalog.get(i);
            System.out.printf("   %-5d %-22s %-18s Rs.%-9.2f %-8d %.1f* \n",
                    i + 1, p.getName(), p.getCategory(),
                    p.getPrice(), p.getStock(), p.getRating());
        }
        System.out.println(CYAN + BOLD + "   =======================================================================" + RESET);
    }

    static void searchProduct() {
        if (catalog.isEmpty()) {
            System.out.println(YELLOW + "   [!] No products available in the catalog." + RESET);
            return;
        }
        System.out.print(BOLD + "   Enter product name or category to search: " + RESET);
        String search = sc.nextLine().trim();
        if (search.isEmpty()) {
            System.out.println(YELLOW + "   [!] Search field cannot be empty." + RESET);
            return;
        }
        boolean found = false;
        System.out.println(CYAN + BOLD + "\n   ================ SEARCH RESULTS ================" + RESET);
        System.out.printf(BOLD + "   %-5s %-22s %-18s %-12s %-8s\n" + RESET,
                "No.", "Product Name", "Category", "Price", "Stock");
        System.out.println("   --------------------------------------------------------------");
        for (int i = 0; i < catalog.size(); i++) {
            Product p = catalog.get(i);
            if (p.getName().toLowerCase().contains(search.toLowerCase()) ||
                p.getCategory().toLowerCase().contains(search.toLowerCase())) {
                System.out.printf("   %-5d %-22s %-18s Rs.%-9.2f %-8d\n",
                        i + 1, p.getName(), p.getCategory(),
                        p.getPrice(), p.getStock());
                found = true;
            }
        }
        if (!found) {
            System.out.println(YELLOW + "   [!] No product found with that name or category." + RESET);
        }
        System.out.println(CYAN + BOLD + "   =================================================" + RESET);
    }

    static void filterByCategory() {
        System.out.print(BOLD + "   Enter category to filter (Electronics/Accessories/Clothing/Footwear/Bags): " + RESET);
        String cat = sc.nextLine().trim();
        boolean found = false;
        System.out.println(CYAN + BOLD + "\n   ================ FILTERED CATALOG ================" + RESET);
        System.out.printf(BOLD + "   %-5s %-22s %-12s %-8s\n" + RESET, "No.", "Product Name", "Price", "Stock");
        System.out.println("   --------------------------------------------------");
        for (int i = 0; i < catalog.size(); i++) {
            Product p = catalog.get(i);
            if (p.getCategory().equalsIgnoreCase(cat)) {
                System.out.printf("   %-5d %-22s Rs.%-9.2f %-8d\n", i + 1, p.getName(), p.getPrice(), p.getStock());
                found = true;
            }
        }
        if (!found) {
            System.out.println(YELLOW + "   [!] No products found in this category." + RESET);
        }
        System.out.println(CYAN + BOLD + "   ==================================================" + RESET);
    }

    static void sortByPriceAscending() {
        ArrayList<Product> sortedList = new ArrayList<>(catalog);
        for (int i = 0; i < sortedList.size() - 1; i++) {
            for (int j = 0; j < sortedList.size() - i - 1; j++) {
                if (sortedList.get(j).getPrice() > sortedList.get(j + 1).getPrice()) {
                    Product temp = sortedList.get(j);
                    sortedList.set(j, sortedList.get(j + 1));
                    sortedList.set(j + 1, temp);
                }
            }
        }
        System.out.println(CYAN + BOLD + "\n   ========== PRODUCTS SORTED BY PRICE (LOW TO HIGH) ==========" + RESET);
        System.out.printf(BOLD + "   %-22s %-18s %-12s %-8s\n" + RESET, "Product Name", "Category", "Price", "Stock");
        System.out.println("   ----------------------------------------------------------------");
        for (Product p : sortedList) {
            System.out.printf("   %-22s %-18s Rs.%-9.2f %-8d\n", p.getName(), p.getCategory(), p.getPrice(), p.getStock());
        }
        System.out.println(CYAN + BOLD + "   ================================================================" + RESET);
    }

    static void sortByPriceDescending() {
        ArrayList<Product> sortedList = new ArrayList<>(catalog);
        for (int i = 0; i < sortedList.size() - 1; i++) {
            for (int j = 0; j < sortedList.size() - i - 1; j++) {
                if (sortedList.get(j).getPrice() < sortedList.get(j + 1).getPrice()) {
                    Product temp = sortedList.get(j);
                    sortedList.set(j, sortedList.get(j + 1));
                    sortedList.set(j + 1, temp);
                }
            }
        }
        System.out.println(CYAN + BOLD + "\n   ========== PRODUCTS SORTED BY PRICE (HIGH TO LOW) ==========" + RESET);
        System.out.printf(BOLD + "   %-22s %-18s %-12s %-8s\n" + RESET, "Product Name", "Category", "Price", "Stock");
        System.out.println("   ----------------------------------------------------------------");
        for (Product p : sortedList) {
            System.out.printf("   %-22s %-18s Rs.%-9.2f %-8d\n", p.getName(), p.getCategory(), p.getPrice(), p.getStock());
        }
        System.out.println(CYAN + BOLD + "   ================================================================" + RESET);
    }

    static void addToCart() {
        if (catalog.isEmpty()) {
            System.out.println(YELLOW + "   [!] No products available." + RESET);
            return;
        }
        for (int i = 0; i < catalog.size(); i++) {
            Product p = catalog.get(i);
            System.out.println("   " + (i + 1) + ". " + p.getName() + " - Rs. " + p.getPrice() + " (Stock: " + p.getStock() + ")");
        }
        System.out.print(BOLD + "\n   Enter product number to add: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid input." + RESET);
            sc.next();
            return;
        }
        int n = sc.nextInt();
        sc.nextLine();

        if (n < 1 || n > catalog.size()) {
            System.out.println(YELLOW + "   [!] Invalid product number!" + RESET);
            return;
        }
        Product p = catalog.get(n - 1);
        if (p.getStock() == 0) {
            System.out.println(YELLOW + "   [!] " + p.getName() + " is out of stock." + RESET);
            return;
        }
        System.out.print(BOLD + "   Enter quantity: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid quantity input." + RESET);
            sc.next();
            return;
        }
        int q = sc.nextInt();
        sc.nextLine();

        if (q <= 0) {
            System.out.println(YELLOW + "   [!] Quantity must be greater than 0!" + RESET);
            return;
        }

        int index = -1;
        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).getName().equals(p.getName())) {
                index = i;
            }
        }
        int alreadyInCart = 0;
        if (index != -1) {
            alreadyInCart = qty.get(index);
        }

        if (alreadyInCart + q > p.getStock()) {
            System.out.println(YELLOW + "   [!] Not enough stock! Only " + p.getStock() + " available, you already have " + alreadyInCart + " in cart." + RESET);
            return;
        }
        if (index == -1) {
            cart.add(p);
            qty.add(q);
        } else {
            qty.set(index, alreadyInCart + q);
        }
        System.out.println(GREEN + "   [OK] " + q + " x " + p.getName() + " added to cart." + RESET);
    }

    static void updateQuantity() {
        if (cart.isEmpty()) {
            System.out.println(YELLOW + "   [!] Your cart is empty." + RESET);
            return;
        }
        for (int i = 0; i < cart.size(); i++) {
            System.out.println("   " + (i + 1) + ". " + cart.get(i).getName() + " x " + qty.get(i));
        }
        System.out.print(BOLD + "\n   Enter item number to update: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid input." + RESET);
            sc.next();
            return;
        }
        int n = sc.nextInt();
        sc.nextLine();

        if (n < 1 || n > cart.size()) {
            System.out.println(YELLOW + "   [!] Invalid item number!" + RESET);
            return;
        }
        Product p = cart.get(n - 1);
        System.out.print(BOLD + "   Enter new quantity: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid quantity input." + RESET);
            sc.next();
            return;
        }
        int newQty = sc.nextInt();
        sc.nextLine();

        if (newQty <= 0) {
            System.out.println(YELLOW + "   [!] Quantity must be greater than 0! Use option to remove item." + RESET);
            return;
        }
        if (newQty > p.getStock()) {
            System.out.println(YELLOW + "   [!] Not enough stock! Only " + p.getStock() + " available." + RESET);
            return;
        }
        qty.set(n - 1, newQty);
        System.out.println(GREEN + "   [OK] Quantity of " + p.getName() + " updated to " + newQty + "." + RESET);
    }

    static void removeItem() {
        if (cart.isEmpty()) {
            System.out.println(YELLOW + "   [!] Your cart is empty." + RESET);
            return;
        }
        for (int i = 0; i < cart.size(); i++) {
            System.out.println("   " + (i + 1) + ". " + cart.get(i).getName() + " x " + qty.get(i));
        }
        System.out.print(BOLD + "\n   Enter item number to remove: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid input." + RESET);
            sc.next();
            return;
        }
        int n = sc.nextInt();
        sc.nextLine();

        if (n < 1 || n > cart.size()) {
            System.out.println(YELLOW + "   [!] Invalid item number!" + RESET);
            return;
        }
        String name = cart.get(n - 1).getName();
        cart.remove(n - 1);
        qty.remove(n - 1);
        System.out.println(GREEN + "   [OK] " + name + " removed from cart." + RESET);
    }

    static void clearCart() {
        cart.clear();
        qty.clear();
        System.out.println(GREEN + "   [OK] Shopping cart cleared successfully." + RESET);
    }

    static void viewCartSummary() {
        if (cart.isEmpty()) {
            System.out.println(YELLOW + "   [!] Your cart is empty." + RESET);
            return;
        }
        double total = 0;
        System.out.println(CYAN + BOLD + "\n   ================== CART SUMMARY ===================" + RESET);
        System.out.printf(BOLD + "   %-4s %-20s %-9s %-5s %s\n" + RESET, "No.", "Name", "Price", "Qty", "Subtotal");
        System.out.println("   -----------------------------------------------------");
        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            int q = qty.get(i);
            double sub = p.getPrice() * q;
            total = total + sub;
            System.out.printf("   %-4d %-20s %-9.2f %-5d %.2f\n",
                    i + 1, p.getName(), p.getPrice(), q, sub);
        }
        System.out.println("   -----------------------------------------------------");
        double discount = 0;
        if (total > 5000) {
            discount = total * 0.10;
        }
        double gst = (total - discount) * 0.18;
        double finalTotal = total - discount + gst;
        System.out.println("   Total Amount : Rs. " + total);
        System.out.println("   Discount     : Rs. " + discount);
        System.out.println("   GST (18%)    : Rs. " + gst);
        System.out.println(GREEN + BOLD + "   Final Total  : Rs. " + finalTotal + RESET);
        System.out.println(CYAN + BOLD + "   =====================================================" + RESET);
    }

    static void checkoutOrder() {
        if (cart.isEmpty()) {
            System.out.println(YELLOW + "   [!] Your cart is empty. Cannot checkout." + RESET);
            return;
        }
        viewCartSummary();
        System.out.print(BOLD + "   Do you have a promo code? (y/n): " + RESET);
        String choice = sc.nextLine().trim();
        double discountMultiplier = 0.0;
        if (choice.equalsIgnoreCase("y")) {
            System.out.print(BOLD + "   Enter coupon code: " + RESET);
            String code = sc.nextLine().trim();
            if (coupons.contains(code)) {
                System.out.println(GREEN + "   [OK] Coupon applied successfully! 15% extra discount." + RESET);
                discountMultiplier = 0.15;
            } else {
                System.out.println(YELLOW + "   [!] Invalid coupon code." + RESET);
            }
        }

        double total = 0;
        for (int i = 0; i < cart.size(); i++) {
            total += cart.get(i).getPrice() * qty.get(i);
        }
        double bulkDiscount = total > 5000 ? total * 0.10 : 0;
        double couponDiscount = (total - bulkDiscount) * discountMultiplier;
        double taxableAmount = total - bulkDiscount - couponDiscount;
        double gst = taxableAmount * 0.18;
        double finalAmount = taxableAmount + gst;

        System.out.println(PURPLE + BOLD + "\n   --- PAYMENT GATEWAY ---" + RESET);
        System.out.println("   1. Wallet (Balance: Rs. " + currentUser.getWalletBalance() + ")");
        System.out.println("   2. Credit / Debit Card");
        System.out.println("   3. Cash on Delivery");
        System.out.print(BOLD + "   Select payment mode (1-3): " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid payment option." + RESET);
            sc.next();
            return;
        }
        int payMode = sc.nextInt();
        sc.nextLine();

        if (payMode == 1) {
            if (currentUser.getWalletBalance() < finalAmount) {
                System.out.println(YELLOW + "   [!] Insufficient wallet balance. Transaction failed." + RESET);
                return;
            } else {
                currentUser.setWalletBalance(currentUser.getWalletBalance() - finalAmount);
                System.out.println(GREEN + "   [OK] Payment successful via Wallet. Remaining balance: Rs. " + currentUser.getWalletBalance() + RESET);
            }
        } else if (payMode == 2) {
            System.out.print(BOLD + "   Enter 16-digit card number: " + RESET);
            String card = sc.nextLine().trim();
            if (card.length() != 16) {
                System.out.println(YELLOW + "   [!] Invalid card number. Transaction failed." + RESET);
                return;
            }
            System.out.println(GREEN + "   [OK] Card payment processed successfully." + RESET);
        } else {
            System.out.println(GREEN + "   [OK] Cash on Delivery selected." + RESET);
        }

        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            int q = qty.get(i);
            p.setStock(p.getStock() - q);
        }

        int orderId = 1000 + orderHistory.size() + 1;
        Order newOrder = new Order(orderId, cart, qty, finalAmount, "2026-06-06", "Confirmed");
        orderHistory.add(newOrder);

        System.out.println(GREEN + BOLD + "\n   [OK] Order Placed Successfully! Order ID: " + orderId + RESET);
        cart.clear();
        qty.clear();
    }

    static void viewOrderHistory() {
        if (orderHistory.isEmpty()) {
            System.out.println(YELLOW + "   [!] No past orders found." + RESET);
            return;
        }
        System.out.println(CYAN + BOLD + "\n   ================ ORDER HISTORY ==================" + RESET);
        for (Order o : orderHistory) {
            System.out.println("   Order ID   : " + o.getOrderId());
            System.out.println("   Date       : " + o.getOrderDate());
            System.out.println("   Status     : " + o.getStatus());
            System.out.println("   Total Paid : Rs. " + o.getTotalAmount());
            System.out.println("   Items      :");
            for (int i = 0; i < o.getItems().size(); i++) {
                System.out.println("      - " + o.getItems().get(i).getName() + " (x" + o.getQuantities().get(i) + ")");
            }
            System.out.println("   ------------------------------------------------");
        }
        System.out.println(CYAN + BOLD + "   =================================================" + RESET);
    }

    static void cancelOrder() {
        if (orderHistory.isEmpty()) {
            System.out.println(YELLOW + "   [!] No orders to cancel." + RESET);
            return;
        }
        System.out.print(BOLD + "   Enter Order ID to cancel: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid input." + RESET);
            sc.next();
            return;
        }
        int id = sc.nextInt();
        sc.nextLine();
        boolean found = false;
        for (Order o : orderHistory) {
            if (o.getOrderId() == id) {
                found = true;
                if (o.getStatus().equals("Cancelled")) {
                    System.out.println(YELLOW + "   [!] Order is already cancelled." + RESET);
                } else {
                    o.setStatus("Cancelled");
                    for (int i = 0; i < o.getItems().size(); i++) {
                        Product p = o.getItems().get(i);
                        p.setStock(p.getStock() + o.getQuantities().get(i));
                    }
                    System.out.println(GREEN + "   [OK] Order #" + id + " has been successfully cancelled and stock restored." + RESET);
                }
            }
        }
        if (!found) {
            System.out.println(YELLOW + "   [!] Order ID not found." + RESET);
        }
    }

    static void addProductToCatalogAdmin() {
        if (!currentUser.isAdmin()) {
            System.out.println(YELLOW + "   [!] Access Denied! Admin privileges required." + RESET);
            return;
        }
        System.out.print(BOLD + "   Enter product name: " + RESET);
        String name = sc.nextLine().trim();
        System.out.print(BOLD + "   Enter category: " + RESET);
        String cat = sc.nextLine().trim();
        System.out.print(BOLD + "   Enter price: " + RESET);
        if (!sc.hasNextDouble()) {
            System.out.println(YELLOW + "   [!] Invalid price." + RESET);
            sc.next();
            return;
        }
        double price = sc.nextDouble();
        System.out.print(BOLD + "   Enter stock quantity: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid stock." + RESET);
            sc.next();
            return;
        }
        int stock = sc.nextInt();
        sc.nextLine();

        catalog.add(new Product(name, cat, price, stock));
        System.out.println(GREEN + "   [OK] Product added to catalog successfully." + RESET);
    }

    static void updateProductStockAdmin() {
        if (!currentUser.isAdmin()) {
            System.out.println(YELLOW + "   [!] Access Denied! Admin privileges required." + RESET);
            return;
        }
        browseCatalog();
        System.out.print(BOLD + "   Enter product number to update stock: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid input." + RESET);
            sc.next();
            return;
        }
        int idx = sc.nextInt();
        sc.nextLine();
        if (idx < 1 || idx > catalog.size()) {
            System.out.println(YELLOW + "   [!] Invalid product number." + RESET);
            return;
        }
        Product p = catalog.get(idx - 1);
        System.out.print(BOLD + "   Enter additional stock quantity to add: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid quantity." + RESET);
            sc.next();
            return;
        }
        int addStock = sc.nextInt();
        sc.nextLine();
        p.setStock(p.getStock() + addStock);
        System.out.println(GREEN + "   [OK] Stock updated successfully. New stock: " + p.getStock() + RESET);
    }

    static void removeProductAdmin() {
        if (!currentUser.isAdmin()) {
            System.out.println(YELLOW + "   [!] Access Denied! Admin privileges required." + RESET);
            return;
        }
        browseCatalog();
        System.out.print(BOLD + "   Enter product number to remove: " + RESET);
        if (!sc.hasNextInt()) {
            System.out.println(YELLOW + "   [!] Invalid input." + RESET);
            sc.next();
            return;
        }
        int idx = sc.nextInt();
        sc.nextLine();
        if (idx < 1 || idx > catalog.size()) {
            System.out.println(YELLOW + "   [!] Invalid product number." + RESET);
            return;
        }
        Product removed = catalog.remove(idx - 1);
        System.out.println(GREEN + "   [OK] Product '" + removed.getName() + "' removed from catalog." + RESET);
    }

    static void userProfileMenu() {
        System.out.println(CYAN + BOLD + "\n   ================== USER PROFILE ==================" + RESET);
        System.out.println("   Username : " + currentUser.getUsername());
        System.out.println("   Email    : " + currentUser.getEmail());
        System.out.println("   Phone    : " + currentUser.getPhone());
        System.out.println("   Wallet   : Rs. " + currentUser.getWalletBalance());
        System.out.println("   Role     : " + (currentUser.isAdmin() ? "Seller/Admin" : "Consumer"));
        System.out.println(CYAN + BOLD + "   ==================================================" + RESET);
        System.out.print(BOLD + "   Do you want to add money to your wallet? (y/n): " + RESET);
        String ch = sc.nextLine().trim();
        if (ch.equalsIgnoreCase("y")) {
            System.out.print(BOLD + "   Enter amount to add: " + RESET);
            if (!sc.hasNextDouble()) {
                System.out.println(YELLOW + "   [!] Invalid amount." + RESET);
                sc.next();
                return;
            }
            double amt = sc.nextDouble();
            sc.nextLine();
            if (amt <= 0) {
                System.out.println(YELLOW + "   [!] Amount must be greater than zero." + RESET);
                return;
            }
            currentUser.setWalletBalance(currentUser.getWalletBalance() + amt);
            System.out.println(GREEN + "   [OK] Wallet updated successfully. New Balance: Rs. " + currentUser.getWalletBalance() + RESET);
        }
    }

    static void printHeader() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println(CYAN + BOLD + "  ╔════════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                            ║");
        System.out.println("  ║               E-COMMERCE PORTAL BACKEND                    ║");
        System.out.println("  ║                Product Catalog & Cart Manager              ║");
        System.out.println("  ║                                                            ║");
        System.out.println("  ╚════════════════════════════════════════════════════════════╝" + RESET);
    }

    static void printMenuOptions() {
        System.out.println(PURPLE + BOLD + "\n   ====================== MAIN MENU ======================" + RESET);
        System.out.println(GREEN + "     [1]" + RESET + " Browse Product Catalog");
        System.out.println(GREEN + "     [2]" + RESET + " Search Product by Name / Category");
        System.out.println(GREEN + "     [3]" + RESET + " Filter Products by Category");
        System.out.println(GREEN + "     [4]" + RESET + " Sort Products by Price");
        System.out.println(GREEN + "     [5]" + RESET + " Add Product to Shopping Cart");
        System.out.println(GREEN + "     [6]" + RESET + " Update Cart Item Quantity");
        System.out.println(GREEN + "     [7]" + RESET + " Remove Item from Cart");
        System.out.println(GREEN + "     [8]" + RESET + " Clear Entire Cart");
        System.out.println(GREEN + "     [9]" + RESET + " View Cart Summary & Calculate Total");
        System.out.println(GREEN + "    [10]" + RESET + " Checkout & Place Order");
        System.out.println(GREEN + "    [11]" + RESET + " View Order History");
        System.out.println(GREEN + "    [12]" + RESET + " Cancel an Order");
        System.out.println(GREEN + "    [13]" + RESET + " View / Manage User Profile & Wallet");
        
        if (currentUser != null && currentUser.isAdmin()) {
            System.out.println(PURPLE + "   ------------------- SELLER / ADMIN CONTROLS -------------------" + RESET);
            System.out.println(GREEN + "    [14]" + RESET + " Admin: Add Product to Catalog");
            System.out.println(GREEN + "    [15]" + RESET + " Admin: Update Stock Quantity");
            System.out.println(GREEN + "    [16]" + RESET + " Admin: Remove Product from Catalog");
        }
        
        System.out.println(GREEN + "    [17]" + RESET + " Logout / Switch Account");
        System.out.println(GREEN + "    [18]" + RESET + " Exit Application");
        System.out.println(PURPLE + BOLD + "   =======================================================" + RESET);
    }

    static void handleUserChoice(int choice, Scanner sc) {
        System.out.println();
        switch (choice) {
            case 1:
                browseCatalog();
                break;
            case 2:
                searchProduct();
                break;
            case 3:
                filterByCategory();
                break;
            case 4:
                System.out.println("   1. Sort Low to High");
                System.out.println("   2. Sort High to Low");
                System.out.print(BOLD + "   Select sorting order (1-2): " + RESET);
                if (sc.hasNextInt()) {
                    int sortOpt = sc.nextInt();
                    sc.nextLine();
                    if (sortOpt == 1) {
                        sortByPriceAscending();
                    } else if (sortOpt == 2) {
                        sortByPriceDescending();
                    } else {
                        System.out.println(YELLOW + "   [!] Invalid option." + RESET);
                    }
                } else {
                    sc.next();
                    System.out.println(YELLOW + "   [!] Invalid input." + RESET);
                }
                break;
            case 5:
                addToCart();
                break;
            case 6:
                updateQuantity();
                break;
            case 7:
                removeItem();
                break;
            case 8:
                clearCart();
                break;
            case 9:
                viewCartSummary();
                break;
            case 10:
                checkoutOrder();
                break;
            case 11:
                viewOrderHistory();
                break;
            case 12:
                cancelOrder();
                break;
            case 13:
                userProfileMenu();
                break;
            case 14:
                addProductToCatalogAdmin();
                break;
            case 15:
                updateProductStockAdmin();
                break;
            case 16:
                removeProductAdmin();
                break;
            case 17:
                currentUser = null;
                System.out.println(GREEN + "   [OK] Logged out successfully." + RESET);
                try { Thread.sleep(1500); } catch (InterruptedException e) {}
                break;
            case 18:
                System.out.println(YELLOW + "   Thank you for using E-Commerce Portal Backend. Goodbye." + RESET);
                try {
                    Thread.sleep(2500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                break;
            default:
                System.out.println(YELLOW + "   [!] Invalid choice! Please select a valid option." + RESET);
        }
    }

    public static void main(String[] args) {
        initializeSystemData();
        int choice;

        do {
            while (currentUser == null) {
                printAuthMenu();
                if (sc.hasNextInt()) {
                    int authChoice = sc.nextInt();
                    sc.nextLine();
                    if (authChoice == 1) {
                        loginUser();
                    } else if (authChoice == 2) {
                        registerUser();
                    } else if (authChoice == 3) {
                        System.out.println(YELLOW + "   Exiting application. Goodbye." + RESET);
                        return;
                    } else {
                        System.out.println(YELLOW + "   [!] Invalid option." + RESET);
                        try { Thread.sleep(1500); } catch (InterruptedException e) {}
                    }
                } else {
                    sc.next();
                    System.out.println(YELLOW + "   [!] Invalid input." + RESET);
                    try { Thread.sleep(1500); } catch (InterruptedException e) {}
                }
            }

            printHeader();
            printMenuOptions();
            
            System.out.print(BOLD + "\n   Enter your choice: " + RESET);
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
                handleUserChoice(choice, sc);
            } else {
                System.out.println(YELLOW + "\n   [!] Invalid input. Please enter a valid number." + RESET);
                sc.next();
                choice = 0;
            }
            
            if (choice != 18 && choice != 17) {
                System.out.println(CYAN + "\n   Press Enter to continue back to the menu..." + RESET);
                sc.nextLine();
            }
            
        } while (choice != 18);
        
        sc.close();
    }
}