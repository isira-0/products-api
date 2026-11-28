package uk.ac.westminster.products_api.Repository;
import uk.ac.westminster.products_api.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<Product> findAllProduct();
    Optional<Product> findById(Long id);
    Product saveProduct(Product product);
    void delete(Long id);
}
