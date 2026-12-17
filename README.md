# Product Catalog (Week 1)

A Java console program that manages a product catalog and tracks stock levels in memory.

## Features

- Add products (ID, name, price, initial stock)
- List all products
- Increase / decrease stock (stock can never go below zero)
- Menu loop that runs until you choose Exit

## Project structure

```
src/
  Product.java    - product data + stock rules
  Inventory.java  - ArrayList of products: add, find, list
  Main.java       - menu and user input
```

## Requirements

- JDK 11 or newer (check with `java -version` and `javac -version`)

## Compile

From the project root:

```bash
mkdir -p out
javac -d out src/*.java
```

## Run

```bash
java -cp out Main
```

## Example session

```
1) Add product
2) List products
3) Increase stock
4) Decrease stock
5) Exit
Choose an option: 4
Product ID: 1
Amount: 999
Error: only 10 in stock; cannot remove 999.
```

## Notes

Data is stored in memory only, so it is lost when the program exits.