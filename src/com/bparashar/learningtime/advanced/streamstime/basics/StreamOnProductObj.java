package com.bparashar.learningtime.advanced.streamstime.basics;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamOnProductObj {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>(4);
        products.add(new Product("AC", 50.05));
        products.add(new Product("Mouse", 25.09));
        products.add(new Product("Keyboard", 35.00));
        products.add(new Product("CPU", 999.00));
        products.add(new Product("Desktop", 99.00));
        for (Product p : products) {
            System.out.println(p.toString());
        }
        System.out.println("Size of Array List is : " + products.size());

        List<String> result = products.stream()
                // Step 1: Filter out products priced less than 50
                .filter(p -> p.price >= 50.00)
                // Step 2: Increase the price by 10%
                .map(p -> new Product(p.name, p.price*1.10))
                // Step 3: Sort by price in descending orde
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                // Step 4: Collect product names into a list
                .map(p -> p.name)
                .collect(Collectors.toList());
        System.out.println(result);

    }
    public static class Product {
        String name;
        double price;

        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public double getPrice() {
            return price;
        }
        @Override
        public String toString() {
            return "Product{name=' " + name + " ', price=" + price + "}";
        }
    }
}
