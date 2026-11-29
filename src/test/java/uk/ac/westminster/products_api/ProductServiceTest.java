package uk.ac.westminster.products_api;

import com.example.shop.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private DigitalProduct digitalProduct;
    private PhysicalProduct physicalProduct;

    @BeforeEach
    void setup() {
        // Digital product - ID 1
        digitalProduct = new DigitalProduct(
                1L,
                "E-book",
                9.99,
                "/dl/1",
                4.2
        );

        // Physical product - ID 2
        physicalProduct = new PhysicalProduct(
                2L,
                "Monitor",
                250.00,
                3.5,
                "60 x 40 cm"
        );
    }

    @Test
    void shouldReturnAllProduct (){

        // Arrange
        when(repository.findAll()).thenReturn(List.of(digitalProduct, physicalProduct));

        // Act
        List<Product> products = service.getAllProducts ();

        // Assert
        assertEquals(2, products.size());
        assertEquals("E-book", products.get(0).getName());


    }

    @Test
    void shouldReturnProductById() {

        // Arrange
        when(repository.findById(1L))
                .thenReturn(Optional.of(digitalProduct));

        // Act
        Product product = service.getById(1L);

        //Assert
        assertEquals("E-book", product.getName());
        assertEquals(9.99, product.getPrice(), 0.001);
    }


    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        // Arrange
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(ProductNotFoundException.class, () -> {
            service.getById(99L);
        });
    }


    @Test
    void shouldSaveNewProduct() {

        // Arrange
        DigitalProduct notes = new DigitalProduct(
                null,
                "Programming Notes",
                15.99,
                "/dl/notes",
                5.0
        );

        when(repository.save(notes)).thenReturn(notes);

        // Act
        Product savedProduct = service.addProduct(notes);

        // Assert
        verify(repository).save(notes);

        assertEquals("Programming Notes", savedProduct.getName());
    }

    @Test
    void shouldDeleteProductWhenFound() {

        // Arrange
        when(repository.findById(1L))
                .thenReturn(Optional.of(digitalProduct));

        // Act
        service.deleteProduct(1L);

        // Assert
        verify(repository).delete(1L);
    }

    @Test
    void shouldNotDeleteWhenProductMissing() {

        // Arrange
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(ProductNotFoundException.class, () -> {
            service.deleteProduct(99L);
        });

        // Verify
        verify(repository, never()).delete(any());
    }

}