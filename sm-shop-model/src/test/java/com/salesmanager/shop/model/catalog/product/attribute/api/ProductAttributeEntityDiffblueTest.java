package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductAttributeEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductAttributeEntity}
   *   <li>{@link ProductAttributeEntity#setAttributeDefault(boolean)}
   *   <li>{@link ProductAttributeEntity#setAttributeDisplayOnly(boolean)}
   *   <li>{@link ProductAttributeEntity#setSortOrder(int)}
   *   <li>{@link ProductAttributeEntity#getSortOrder()}
   *   <li>{@link ProductAttributeEntity#isAttributeDefault()}
   *   <li>{@link ProductAttributeEntity#isAttributeDisplayOnly()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductAttributeEntity.<init>()",
    "int ProductAttributeEntity.getSortOrder()",
    "boolean ProductAttributeEntity.isAttributeDefault()",
    "boolean ProductAttributeEntity.isAttributeDisplayOnly()",
    "void ProductAttributeEntity.setAttributeDefault(boolean)",
    "void ProductAttributeEntity.setAttributeDisplayOnly(boolean)",
    "void ProductAttributeEntity.setSortOrder(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductAttributeEntity actualProductAttributeEntity = new ProductAttributeEntity();
    actualProductAttributeEntity.setAttributeDefault(true);
    actualProductAttributeEntity.setAttributeDisplayOnly(true);
    actualProductAttributeEntity.setSortOrder(1);
    int actualSortOrder = actualProductAttributeEntity.getSortOrder();
    boolean actualIsAttributeDefaultResult = actualProductAttributeEntity.isAttributeDefault();
    boolean actualIsAttributeDisplayOnlyResult =
        actualProductAttributeEntity.isAttributeDisplayOnly();

    // Assert
    assertEquals(0L, actualProductAttributeEntity.getId().longValue());
    assertEquals(1, actualSortOrder);
    assertTrue(actualIsAttributeDefaultResult);
    assertTrue(actualIsAttributeDisplayOnlyResult);
  }
}
