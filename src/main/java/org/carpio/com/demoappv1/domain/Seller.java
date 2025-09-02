package org.carpio.com.demoappv1.domain;

public class Seller {
    private String name;
    private String store;
    private Product product;

    public Seller(String name, String store, Product product) {
        this.name = name;
        this.store = store;
        this.product = product;
    }

    public Seller(Product product) {
        this.product = product;
    }

    public void showSellerInfo() {
        System.out.println("Seller: " + name + ", Store: " + store);
        System.out.println("Product: " + product.getName() + ", Price: $" + product.getPrice());
    }

    public void setStore(String store) {
        this.store = store;
    }

    public void setName(String name) {
        this.name = name;
    }
}
