package com.example.StoreScoutApplication.cli;

import com.example.StoreScoutApplication.model.Product;
import com.example.StoreScoutApplication.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class CliRunner implements CommandLineRunner {

    private final ProductService productService;

    public CliRunner(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void run(String... args) throws Exception {
        printBanner();
        System.out.println("Welcome to StoreScout! Type 'help' for commands. ");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\n>");
            String input = scanner.nextLine().trim();
            String[] parts = input.split("\\s+", 2);
            String command = parts[0].toLowerCase();

            switch (command) {
                case "list" -> handleList();
                case "view" -> handleView(parts);
                case "category" -> handleCategory(parts);
                case "categories" -> handleCategories();
                case "add" -> handleAdd(scanner);
                case "help" -> printHelp();
                case "exit" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default ->  System.out.println("Unknown command! "+ command+ " '\n"+ " Available commands: list, view <id>, category <name>, add, exit");
            }
        }

    }

    private void handleList() {
        List<Product> productList = productService.findAllProducts();
        printProductTable(productList);
        System.out.println("List complete.");

    }

    private void handleView(String[] parts) {
        if(parts.length < 2) {
            System.out.println("Usage: view <product_id>");
            return;
        }
        try{
            int id = Integer.parseInt(parts[1]);
            System.out.println("Fetching the product "+id+"...");
            Optional<Product> product = productService.findProductById(id);
            if(product.isPresent()){
                printProductDetails(product.get());
            } else {
                System.out.println("Error: Product with ID "+id+" not found (404).");
            }
        }catch (NumberFormatException e) {
            System.out.println("Error: ID must be a number.");
        }
    }

    private void handleCategory(String[] parts) {
        if(parts.length < 2) {
            System.out.println("Usage: category <category_name>");
            return;
        }
        List<Product> productList = productService.findProductByCategory(parts[1]);
        printProductTable(productList);
        System.out.println("Category search complete.");
    }

    private void handleCategories() {
        List<String> categories = productService.findAllCategories();
        System.out.println("Available categories:");
        categories.forEach(System.out::println);
    }

    private void handleAdd(Scanner scanner) {
        System.out.println("Enter product title: ");
        String title = scanner.nextLine().trim();
        System.out.println("Enter product price: ");
        double price = Double.parseDouble(scanner.nextLine().trim());
        System.out.println("Enter product category: ");
        String category = scanner.nextLine().trim();
        System.out.println("Enter product description: ");
        String description = scanner.nextLine().trim();

        System.out.println("Sending data to the server...");
        Product newProduct = new Product(null, title, price, category, description);
        Product createdProduct = productService.saveProduct(newProduct);
        System.out.println("Product created with ID: " + createdProduct.id());

    }

    private void printProductDetails(Product product) {
        System.out.println(" Product details:");
        System.out.println("-".repeat(50));
        System.out.printf("%-12s %s%n", "Name:", product.title());
        System.out.printf("%-12s $%.2f%n", "Price:", product.price());
        System.out.printf("%-12s %s%n", "Category:", product.category());
        System.out.printf("%-12s %s%n", "Description:", product.description());
        System.out.println("-".repeat(50));
    }

    private void printProductTable(List<Product> products) {
        System.out.println("ID | Title | Price | Category");
        System.out.println("-----------------------------------");
        for (Product product : products) {
            System.out.printf("%d | %s | %.2f | %s%n",
                    product.id(), product.title(), product.price(), product.category());
        }
    }

    private void printBanner() {
        System.out.println("""
            _____ _                    _____ _
           / ____| |                  / ____| |
          | (___ | |_ ___  _ __ ___  | (___ | | _____  _   _ | |_
           \\___ \\| __/ _ \\| '__/ _ \\  \\___ \\| |/ / _ \\| | | || __|
           ____) | || (_) | | |  __/  ____) |   < (_) | |_| || |_
          |_____/ \\__\\___/|_|  \\___| |_____/|_|\\_\\___/ \\__,_| \\__|
        """);
    }

    private void printHelp() {
        System.out.println("Available commands: list, view <id>, category <name>, categories, add");
    }
}
