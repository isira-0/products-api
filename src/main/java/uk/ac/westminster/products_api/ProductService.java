package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.Repository.ProductRepository;
import uk.ac.westminster.products_api.exceptions.ProductNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository repository;
    private List <Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public List<Product>  getAllProducts() {
        return products;
    }

    //public Product addProduct (Product product) {
      //  product.setId(nextId++);
        //products.add(product);
        //return product;
    //}

    public Optional <Product> getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    //public void deleteProduct(Long id) {
      //  products.removeIf(p -> p.getId().equals(id));
    //}

    public List<Product> findByName (String name) {
        return products.stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }

    public ProductService(ProductRepository productRepository) {
        this.repository = productRepository;
        DigitalProduct dp = new DigitalProduct();
        dp.setId(nextId++);
        dp.setName("Windows 11");
        dp.setPrice(49.99);
        dp.setDownloadUrl("https://download.microsoft.com/windows11");
        dp.setFileSize(5500);

        products.add(dp);

        PhysicalProduct pp = new PhysicalProduct();
        pp.setId(nextId++);
        pp.setName("Gaming Computer");
        pp.setPrice(5000);
        pp.setWeightKg(2.0);
        pp.setDimensions("45cm x 15cm x20cm");

        products.add(pp);
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();

        for (Product p : products) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }

    public List<Product> findAll() {
        return repository.findAllProduct();
    }

    public void findById(Long id) {
        repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        return repository.saveProduct(product);
    }

    public void deleteProduct(Long id) {
        findById(id);
        repository.delete(id);
    }
}
