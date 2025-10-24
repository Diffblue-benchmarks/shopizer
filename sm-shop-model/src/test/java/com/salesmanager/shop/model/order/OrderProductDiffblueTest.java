package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderProduct}
   *   <li>{@link OrderProduct#setSku(String)}
   *   <li>{@link OrderProduct#getSku()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderProduct.<init>()",
    "String OrderProduct.getSku()",
    "void OrderProduct.setSku(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderProduct actualOrderProduct = new OrderProduct();
    actualOrderProduct.setSku("Sku");

    // Assert
    assertEquals("Sku", actualOrderProduct.getSku());
    assertEquals(0L, actualOrderProduct.getId().longValue());
  }
}
