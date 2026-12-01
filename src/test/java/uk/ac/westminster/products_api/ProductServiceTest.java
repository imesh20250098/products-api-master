package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Proves the testability claim: ProductService is built with plain `new` and handed
// a fake repository - no Spring container, no InMemoryProductRepository.
class ProductServiceTest {

    private static class FakeRepository implements ProductRepository {
        public List<Product> findAll() { return List.of(); }
        public Optional<Product> findById(Long id) { return Optional.empty(); }
        public Product save(Product p) { p.setId(42L); return p; }
        public void delete(Long id) { }
    }

    private final ProductService service = new ProductService(new FakeRepository());

    @Test
    void getProductByIdThrowsWhenRepositoryHasNothing() {
        assertThrows(ProductNotFoundException.class, () -> service.getProductById(999L));
    }

    @Test
    void addProductReturnsWhatTheRepositorySaved() {
        Product saved = service.addProduct(new DigitalProduct(null, "Course", 20.0, "/dl/9", 1.0));
        assertEquals(42L, saved.getId());
    }
}
