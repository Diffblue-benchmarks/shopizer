package com.salesmanager.shop.model.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.ReadableProduct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductList}
   *   <li>{@link ProductList#setMaxPrice(BigDecimal)}
   *   <li>{@link ProductList#setMinPrice(BigDecimal)}
   *   <li>{@link ProductList#setProductCount(int)}
   *   <li>{@link ProductList#setProducts(List)}
   *   <li>{@link ProductList#getMaxPrice()}
   *   <li>{@link ProductList#getMinPrice()}
   *   <li>{@link ProductList#getProductCount()}
   *   <li>{@link ProductList#getProducts()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductList.<init>()",
    "BigDecimal ProductList.getMaxPrice()",
    "BigDecimal ProductList.getMinPrice()",
    "int ProductList.getProductCount()",
    "List ProductList.getProducts()",
    "void ProductList.setMaxPrice(BigDecimal)",
    "void ProductList.setMinPrice(BigDecimal)",
    "void ProductList.setProductCount(int)",
    "void ProductList.setProducts(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductList actualProductList = new ProductList();
    BigDecimal maxPrice = new BigDecimal("2.3");
    actualProductList.setMaxPrice(maxPrice);
    BigDecimal minPrice = new BigDecimal("2.3");
    actualProductList.setMinPrice(minPrice);
    actualProductList.setProductCount(3);
    ArrayList<ReadableProduct> products = new ArrayList<>();
    actualProductList.setProducts(products);
    BigDecimal actualMaxPrice = actualProductList.getMaxPrice();
    BigDecimal actualMinPrice = actualProductList.getMinPrice();
    int actualProductCount = actualProductList.getProductCount();
    List<ReadableProduct> actualProducts = actualProductList.getProducts();

    // Assert
    assertEquals(3, actualProductCount);
    assertTrue(actualProducts.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualMaxPrice);
    assertEquals(new BigDecimal("2.3"), actualMinPrice);
    assertSame(maxPrice, actualMaxPrice);
    assertSame(minPrice, actualMinPrice);
    assertSame(products, actualProducts);
  }
}
