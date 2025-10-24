package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductAttribute;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableOrderProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableOrderProduct}
   *   <li>{@link PersistableOrderProduct#setAttributes(List)}
   *   <li>{@link PersistableOrderProduct#setPrice(BigDecimal)}
   *   <li>{@link PersistableOrderProduct#getAttributes()}
   *   <li>{@link PersistableOrderProduct#getPrice()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableOrderProduct.<init>()",
    "List PersistableOrderProduct.getAttributes()",
    "BigDecimal PersistableOrderProduct.getPrice()",
    "void PersistableOrderProduct.setAttributes(List)",
    "void PersistableOrderProduct.setPrice(BigDecimal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableOrderProduct actualPersistableOrderProduct = new PersistableOrderProduct();
    ArrayList<ProductAttribute> attributes = new ArrayList<>();
    actualPersistableOrderProduct.setAttributes(attributes);
    BigDecimal price = new BigDecimal("2.3");
    actualPersistableOrderProduct.setPrice(price);
    List<ProductAttribute> actualAttributes = actualPersistableOrderProduct.getAttributes();
    BigDecimal actualPrice = actualPersistableOrderProduct.getPrice();

    // Assert
    assertNull(actualPersistableOrderProduct.getProduct());
    assertNull(actualPersistableOrderProduct.getSku());
    assertEquals(0, actualPersistableOrderProduct.getOrderedQuantity());
    assertEquals(0L, actualPersistableOrderProduct.getId().longValue());
    assertTrue(actualAttributes.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualPrice);
    assertSame(price, actualPrice);
    assertSame(attributes, actualAttributes);
  }
}
