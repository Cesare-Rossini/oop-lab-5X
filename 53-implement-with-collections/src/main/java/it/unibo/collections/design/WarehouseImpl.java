package it.unibo.collections.design;

import java.util.Set;
import java.util.Iterator;
import java.util.LinkedHashSet;

import it.unibo.collections.design.api.Product;
import it.unibo.collections.design.api.Warehouse;

public class WarehouseImpl implements Warehouse {

    final private Set<Product> products;

    public WarehouseImpl() {
        this.products = new LinkedHashSet<Product>();
    }

    @Override
    public void addProduct(Product p) {
        this.products.add(p);        
    }

    @Override
    public Set<String> allNames() {
        final Set<String> returnSet = new LinkedHashSet<String>();
        this.products.forEach(e -> returnSet.add(e.getName()));
        return returnSet;
    }

    @Override
    public Set<Product> allProducts() {
        final Set<Product> returnSet = new LinkedHashSet<>();
        this.products.forEach(e -> returnSet.add(e));
        return returnSet;
    }

    @Override
    public boolean containsProduct(Product p) {
        return this.products.contains(p);
    }

    @Override
    public double getQuantity(String name) {
        int counter = 0;
        final Iterator<Product> index = this.products.iterator();
        if (index.hasNext() && index.next().getName() == name) {
            counter++;
        }
        return counter;
    }
    
}
