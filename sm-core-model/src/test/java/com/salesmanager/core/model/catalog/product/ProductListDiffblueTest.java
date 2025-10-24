package com.salesmanager.core.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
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
   *   <li>{@link ProductList#setProducts(List)}
   *   <li>{@link ProductList#getProducts()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductList.<init>()",
    "List ProductList.getProducts()",
    "void ProductList.setProducts(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductList actualProductList = new ProductList();
    ArrayList<Product> products = new ArrayList<>();
    actualProductList.setProducts(products);
    List<Product> actualProducts = actualProductList.getProducts();

    // Assert
    assertEquals(0L, actualProductList.getTotalCount());
    assertTrue(actualProducts.isEmpty());
    assertSame(products, actualProducts);
  }
}
