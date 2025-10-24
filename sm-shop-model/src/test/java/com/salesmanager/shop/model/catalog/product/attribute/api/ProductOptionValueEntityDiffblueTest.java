package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductOptionValueEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductOptionValueEntity}
   *   <li>{@link ProductOptionValueEntity#setOrder(int)}
   *   <li>{@link ProductOptionValueEntity#getOrder()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductOptionValueEntity.<init>()",
    "int ProductOptionValueEntity.getOrder()",
    "void ProductOptionValueEntity.setOrder(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductOptionValueEntity actualProductOptionValueEntity = new ProductOptionValueEntity();
    actualProductOptionValueEntity.setOrder(1);
    int actualOrder = actualProductOptionValueEntity.getOrder();

    // Assert
    assertNull(actualProductOptionValueEntity.getCode());
    assertNull(actualProductOptionValueEntity.getImage());
    assertNull(actualProductOptionValueEntity.getName());
    assertEquals(0, actualProductOptionValueEntity.getSortOrder());
    assertEquals(0L, actualProductOptionValueEntity.getId().longValue());
    assertEquals(1, actualOrder);
    assertFalse(actualProductOptionValueEntity.isDefaultValue());
  }
}
