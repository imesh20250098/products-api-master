package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    // The interface, never the implementation (Dependency Inversion).
    private final ProductRepository repository;

    // No @Autowired: one constructor, so Spring uses it automatically.
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Return all products.
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Find a product using its ID - 404 instead of null when it does not exist.
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Add a new product - the repository assigns the id.
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Delete a product - throws 404 if it is not there.
    public void deleteProduct(Long id) {
        getProductById(id);
        repository.delete(id);
    }

    // Business logic stays in the service: build the summary of every product.
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }
}
