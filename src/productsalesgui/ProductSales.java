
package productsalesgui;

/**
 *
 * @author onkgopotsehume
 */
    // ProductSales.java
import java.util.Arrays;

/**
 * This class handles all product sales calculations and data management
 * Implements the IProductSales interface
 */
public class ProductSales implements IProductSales {
    private final int[][] productSalesData;
    private final int SALES_LIMIT = 500;
    
    /**
     * Constructor - initializes with sample data
     */
    public ProductSales() {
        // Initialize with the sample data from requirements
        this.productSalesData = new int[][] {
            {300, 150, 700}, // Year 1: Microphone, Speakers, Mixing Desk
            {250, 200, 600}  // Year 2: Microphone, Speakers, Mixing Desk
        };
    }
    
    /**
     * Gets the product sales data
     * @return 2D array of product sales
     */
    @Override
    public int[][] GetProductSales() {
        return productSalesData;
    }
    
    /**
     * Calculates total sales across all products and years
     * @return total sales amount
     */
    @Override
    public int GetTotalSales() {
        int total = 0;
        
        // Loop through each year and each product to sum sales
        for (int[] productSalesData1 : productSalesData) {
            for (int product = 0; product < productSalesData1.length; product++) {
                total += productSalesData1[product];
            }
        }
        
        return total;
    }
    
    /**
     * Counts how many sales are over the 500 limit
     * @return number of sales over limit
     */
    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        
        // Count sales that exceed the limit
        for (int[] productSalesData1 : productSalesData) {
            for (int product = 0; product < productSalesData1.length; product++) {
                if (productSalesData1[product] > SALES_LIMIT) {
                    count++;
                }
            }
        }
        
        return count;
    }
    
    /**
     * Counts how many sales are under the 500 limit
     * @return number of sales under limit
     */
    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        
        // Count sales that are below the limit
        for (int[] productSalesData1 : productSalesData) {
            for (int product = 0; product < productSalesData1.length; product++) {
                if (productSalesData1[product] <= SALES_LIMIT) {
                    count++;
                }
            }
        }
        
        return count;
    }
    
    /**
     * Gets the number of years processed
     * @return number of years in the data
     */
    @Override
    public int GetProductsProcessed() {
        return productSalesData.length;
    }
    
    /**
     * Calculates average sales across all products and years
     * @return average sales value
     */
    @Override
    public double GetAverageSales() {
        int totalSales = GetTotalSales();
        int totalEntries = 0;
        
        // Count total number of sales entries
        for (int[] productSalesData1 : productSalesData) {
            totalEntries += productSalesData1.length;
        }
        
        // Calculate and return average
        return (double) totalSales / totalEntries;
    }
}

