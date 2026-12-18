# Product Catalog (Weeks 1-2)

A Java console program that manages a product catalog, tracks stock, takes customer
orders, and saves everything to text files so data survives between runs.

## Features

- Add products, list them, increase / decrease stock (never below zero)
- Place orders: every item is checked first; if any item lacks stock the whole
  order is rejected and nothing changes
- View order history (items, prices at purchase, totals, status)
- Data is saved to `products.txt` and `orders.txt` on exit and loaded on startup
- Missing or corrupted data files start an empty catalog instead of crashing

## Project structure

```
src/
  Product.java       - product data + stock rules
  Inventory.java     - list of products: add, find, list
  OrderStatus.java   - enum: PENDING, COMPLETED, CANCELLED
  OrderItem.java     - productId, quantity, priceAtPurchase
  Order.java         - id, status, list of OrderItem
  OrderService.java  - placeOrder (check all, then reduce) and order history
  FileStorage.java   - save/load products and orders as text lines
  Main.java          - menu and user input
```

## Requirements

- JDK 11 or newer

## Compile

```bash
mkdir -p out
javac -d out src/*.java
```

## Run

Run from the project root so the data files are created there:

```bash
java -cp out Main
```

Always choose **7) Exit** to save your data. Closing the window or pressing Ctrl+C
skips the save.

## Data file formats

`products.txt`: `id,name,price,stock`

`orders.txt`: `orderId,STATUS,productId:quantity:price;productId:quantity:price`

Product names cannot contain commas.