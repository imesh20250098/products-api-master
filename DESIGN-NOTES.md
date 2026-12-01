# Design Notes — Tutorial 7

**(a) Modularity:** I applied the Dependency Inversion Principle by making `ProductService` (`src/main/java/uk/ac/westminster/products_api/ProductService.java`) depend only on the `ProductRepository` interface (`repository/ProductRepository.java`), so all storage now lives in `InMemoryProductRepository` and the service keeps only business logic such as throwing `ProductNotFoundException` and building product summaries.

**(b) Testability:** Because `ProductService` now receives its repository through its constructor instead of creating its own `ArrayList`, a test can hand it a fake repository — `src/test/java/uk/ac/westminster/products_api/ProductServiceTest.java` does exactly this with a Mockito `@Mock` and `@InjectMocks`, without starting Spring, which was impossible when the product list was hard-coded inside the service.

**(c) The swap test:** Moving to a database would mean adding one new class (e.g. `JdbcProductRepository implements ProductRepository`) and removing or de-prioritising `InMemoryProductRepository`, while `ProductService.java`, `ProductController.java` and every endpoint would change by zero lines, because they only know the four methods in `ProductRepository`.
