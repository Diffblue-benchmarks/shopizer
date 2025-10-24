package com.salesmanager.shop.model.catalog.product.type;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductTypeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductType}
   *   <li>{@link ReadableProductType#setDescription(ProductTypeDescription)}
   *   <li>{@link ReadableProductType#getDescription()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductType.<init>()",
    "ProductTypeDescription ReadableProductType.getDescription()",
    "void ReadableProductType.setDescription(ProductTypeDescription)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductType actualReadableProductType = new ReadableProductType();
    ProductTypeDescription description = new ProductTypeDescription();
    actualReadableProductType.setDescription(description);
    ProductTypeDescription actualDescription = actualReadableProductType.getDescription();

    // Assert
    assertNull(actualReadableProductType.getCode());
    assertEquals(0L, actualReadableProductType.getId().longValue());
    assertFalse(actualReadableProductType.isAllowAddToCart());
    assertFalse(actualReadableProductType.isVisible());
    assertSame(description, actualDescription);
  }
}
