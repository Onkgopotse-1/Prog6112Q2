/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package productsalesgui;

/**
 *
 * @author onkgopotsehume
 */
public interface IProductSales {
    // IProductSales.java
/**
 * Interface for product sales calculations
 * Defines the methods required for sales analysis
 */
    int[][] GetProductSales();
    int GetTotalSales();
    int GetSalesOverLimit();
    int GetSalesUnderLimit();
    int GetProductsProcessed();
    double GetAverageSales();
}

