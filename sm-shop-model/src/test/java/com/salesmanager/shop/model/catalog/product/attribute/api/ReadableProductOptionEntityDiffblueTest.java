package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionDescription;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductOptionEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOptionEntity}
   *   <li>{@link ReadableProductOptionEntity#setDescription(ProductOptionDescription)}
   *   <li>{@link ReadableProductOptionEntity#getDescription()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOptionEntity.<init>()",
    "ProductOptionDescription ReadableProductOptionEntity.getDescription()",
    "void ReadableProductOptionEntity.setDescription(ProductOptionDescription)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOptionEntity actualReadableProductOptionEntity =
        new ReadableProductOptionEntity();
    ProductOptionDescription description = new ProductOptionDescription();
    actualReadableProductOptionEntity.setDescription(description);
    ProductOptionDescription actualDescription = actualReadableProductOptionEntity.getDescription();

    // Assert
    assertNull(actualReadableProductOptionEntity.getType());
    assertNull(actualReadableProductOptionEntity.getCode());
    assertEquals(0, actualReadableProductOptionEntity.getOrder());
    assertEquals(0L, actualReadableProductOptionEntity.getId().longValue());
    assertFalse(actualReadableProductOptionEntity.isReadOnly());
    assertSame(description, actualDescription);
  }
}
