/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author onkgopotsehume
 */
public class TestProductSales {
    
    public TestProductSales() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }
// Create ProductSales object for testing
    private ProductSales productSales = new ProductSales();
    
    /**
     * Test that counts sales over the 500 limit correctly
     * Expected: 700 and 600 are over 500 → 2 sales over limit
     */
    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {
        // Arrange
        int expectedOverLimit = 2; // 700 and 600 are over 500
        
        // Act
        int actualOverLimit = productSales.GetSalesOverLimit();
        
        // Assert
        assertEquals("Should return 2 sales over limit", expectedOverLimit, actualOverLimit);
    }
    
    /**
     * Test that counts sales under the 500 limit correctly
     * Expected: 300, 150, 250, 200 are under/equal to 500 → 4 sales under limit
     */
    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {
        // Arrange
        int expectedUnderLimit = 4; // 300, 150, 250, 200 are under/equal to 500
        
        // Act
        int actualUnderLimit = productSales.GetSalesUnderLimit();
        
        // Assert
        assertEquals("Should return 4 sales under limit", expectedUnderLimit, actualUnderLimit);
    }
    
    /**
     * Additional test for total sales calculation
     */
    @Test
    public void GetTotalSales_ReturnsCorrectTotal() {
        // Arrange
        int expectedTotal = 2200; // 300+150+700+250+200+600
        
        // Act
        int actualTotal = productSales.GetTotalSales();
        
        // Assert
        assertEquals("Total sales should be 2200", expectedTotal, actualTotal);
    }
/**
     * Additional test for years processed
     */
    @Test
    public void GetProductsProcessed_ReturnsCorrectYears() {
        // Arrange
        int expectedYears = 2;
        
        // Act
        int actualYears = productSales.GetProductsProcessed();
        
        // Assert
        assertEquals("Should return 2 years processed", expectedYears, actualYears);
    }

    private void assertEquals(String should_return_2_years_processed, int expectedYears, int actualYears) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
    

