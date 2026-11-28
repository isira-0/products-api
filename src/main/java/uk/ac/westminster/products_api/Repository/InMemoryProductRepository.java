package uk.ac.westminster.products_api.Repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.*;
import java.util.Optional;

@Repository

public class InMemoryProductRepository implements ProductRepository{

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        saveProduct(new DigitalProduct(null, "E - Book", 9.99,"/dl/1", 4.2));
        saveProduct(new PhysicalProduct(null, "Curved Monitor", 249.99,"60 x 40", 4.2));


    }
    @Override
    public Product saveProduct(Product product) {
        if (product.getId() == null) {
            product.setId(nextId);
            nextId++;
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAllProduct() {

        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById (Long id) {

        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
