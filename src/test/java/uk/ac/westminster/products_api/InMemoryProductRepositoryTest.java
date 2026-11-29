package uk.ac.westminster.products_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingProductWithNullId() {

        DigitalProduct ebook = new DigitalProduct(
                null,
                "Test E-book",
                9.99,
                "/download/test",
                4.2
        );

        Product savedProduct = repository.save(ebook);

        assertNotNull(savedProduct.getId());
    }

    @Test
    void shouldReturnEmptyWhenProductIdDoesNotExist() {

        Optional<Product> result = repository.findById(99999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldRemoveProductWhenDeleted() {

        DigitalProduct ebook = new DigitalProduct(
                null,
                "Delete Test E-book",
                9.99,
                "/download/delete",
                4.2
        );

        Product savedProduct = repository.save(ebook);

        Long savedId = savedProduct.getId();

        repository.delete(savedId);

        assertTrue(repository.findById(savedId).isEmpty());
    }
}
