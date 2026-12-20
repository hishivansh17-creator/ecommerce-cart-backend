# E-Commerce Portal Backend (CLI)

A console-based **E-Commerce Portal Management System** built in Java. This application simulates a complete online shopping experience, featuring role-based authentication (Consumer and Seller/Admin), dynamic product catalog browsing, shopping cart management, promo code discounts, GST calculation, and wallet-integrated checkout.

---

## Features

### Authentication and User Roles
* **User Registration and Login**: Create new consumer accounts or log in with pre-configured credentials.
* **Role-Based Access Control**: Separates **Consumer** features from **Seller/Admin** inventory management controls.
* **Digital Wallet**: View account details and add funds directly to the user wallet.

### Product Catalog Management
* **Browse Catalog**: View all available products with prices, stock counts, and ratings.
* **Search and Filter**: Search items by keyword (name or category) or filter strictly by category (`Electronics`, `Accessories`, `Clothing`, `Footwear`, `Bags`).
* **Price Sorting**: Sort products dynamically from Low-to-High or High-to-Low using Bubble Sort.

### Shopping Cart and Checkout
* **Cart Operations**: Add items, update quantities (with real-time stock validation), remove specific items, or clear the cart.
* **Dynamic Billing**:
  * Automatic **10% bulk discount** on orders above Rs. 5,000.
  * **Promo Code Support** (`WELCOME10`, `SAVE20`, `MEGA50`) for an additional **15% discount**.
  * Automatic **18% GST** calculation.
* **Multiple Payment Modes**: Pay via **In-App Wallet**, **Credit/Debit Card** (16-digit validation), or **Cash on Delivery (COD)**.
* **Order Management**: View complete order history and cancel confirmed orders (automatically restores product stock).

### Seller / Admin Controls
* Add new products to the store catalog.
* Restock existing product inventory.
* Remove products from the catalog.

---

## Getting Started

### Prerequisites
* **Java Development Kit (JDK)** 8 or higher installed on your machine.
* A terminal or command prompt that supports ANSI escape codes (for colored UI output).

### Installation and Execution
1. **Clone the repository:**
   ```bash
   git clone <your-repository-url>
   cd <repository-folder>
   ```

2. **Compile the Java source file:**
   ```bash
   javac ECommercePortal.java
   ```

3. **Run the application:**
   ```bash
   java ECommercePortal
   ```

---

## Default Credentials and Promo Codes

Use the following pre-loaded accounts to test Consumer and Admin functionalities:

| Role | Username | Password | Initial Wallet Balance |
| :--- | :--- | :--- | :--- |
| **Seller / Admin** | `admin` | `admin123` | Rs. 10,000.00 |
| **Consumer** | `john` | `john123` | Rs. 5,000.00 |

### Valid Promo Codes
* `WELCOME10`
* `SAVE20`
* `MEGA50`

---

## Tech Stack and Concepts Used
* **Language**: Java (Core)
* **Data Structures**: `ArrayList` (Dynamic storage for Catalog, Cart, Users, Orders, and Coupons)
* **OOP Principles**: Encapsulation, Inner Static Classes (`Product`, `User`, `Order`), Modular Methods
* **UI/UX**: ANSI Escape Sequences for terminal colors, screen clearing, and formatted tabular outputs (`printf`)
