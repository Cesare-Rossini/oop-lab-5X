package it.unibo.collections.design;

import java.util.Set;
import java.util.TreeSet;

import it.unibo.collections.design.api.Product;

public class OrderedWarehouse extends WarehouseImpl {

    public OrderedWarehouse() {
        super();
    }
    
    @Override
    public Set<Product> allProducts() {
        final Set<Product> returnSet = new TreeSet<>(super.allProducts());
        return returnSet;
    }
}
