package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductOptionEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductOptionEntity}
   *   <li>{@link ProductOptionEntity#setOrder(int)}
   *   <li>{@link ProductOptionEntity#setType(String)}
   *   <li>{@link ProductOptionEntity#getOrder()}
   *   <li>{@link ProductOptionEntity#getType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductOptionEntity.<init>()",
    "int ProductOptionEntity.getOrder()",
    "String ProductOptionEntity.getType()",
    "void ProductOptionEntity.setOrder(int)",
    "void ProductOptionEntity.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductOptionEntity actualProductOptionEntity = new ProductOptionEntity();
    actualProductOptionEntity.setOrder(1);
    actualProductOptionEntity.setType("Type");
    int actualOrder = actualProductOptionEntity.getOrder();

    // Assert
    assertEquals("Type", actualProductOptionEntity.getType());
    assertNull(actualProductOptionEntity.getCode());
    assertEquals(0L, actualProductOptionEntity.getId().longValue());
    assertEquals(1, actualOrder);
    assertFalse(actualProductOptionEntity.isReadOnly());
  }
}
