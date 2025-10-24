package com.salesmanager.shop.model.catalog.product;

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

public class ReadableProductListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductList}
   *   <li>{@link ReadableProductList#setProducts(List)}
   *   <li>{@link ReadableProductList#getProducts()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductList.<init>()",
    "List ReadableProductList.getProducts()",
    "void ReadableProductList.setProducts(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductList actualReadableProductList = new ReadableProductList();
    ArrayList<ReadableProduct> products = new ArrayList<>();
    actualReadableProductList.setProducts(products);
    List<ReadableProduct> actualProducts = actualReadableProductList.getProducts();

    // Assert
    assertEquals(0, actualReadableProductList.getNumber());
    assertEquals(0, actualReadableProductList.getRecordsFiltered());
    assertEquals(0, actualReadableProductList.getTotalPages());
    assertEquals(0L, actualReadableProductList.getRecordsTotal());
    assertTrue(actualProducts.isEmpty());
    assertSame(products, actualProducts);
  }
}
