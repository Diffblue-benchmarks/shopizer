package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionValueDescription;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductOptionValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOptionValue}
   *   <li>{@link ReadableProductOptionValue#setDescription(ProductOptionValueDescription)}
   *   <li>{@link ReadableProductOptionValue#setPrice(String)}
   *   <li>{@link ReadableProductOptionValue#getDescription()}
   *   <li>{@link ReadableProductOptionValue#getPrice()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOptionValue.<init>()",
    "ProductOptionValueDescription ReadableProductOptionValue.getDescription()",
    "String ReadableProductOptionValue.getPrice()",
    "void ReadableProductOptionValue.setDescription(ProductOptionValueDescription)",
    "void ReadableProductOptionValue.setPrice(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOptionValue actualReadableProductOptionValue = new ReadableProductOptionValue();
    ProductOptionValueDescription description = new ProductOptionValueDescription();
    actualReadableProductOptionValue.setDescription(description);
    actualReadableProductOptionValue.setPrice("Price");
    ProductOptionValueDescription actualDescription =
        actualReadableProductOptionValue.getDescription();

    // Assert
    assertEquals("Price", actualReadableProductOptionValue.getPrice());
    assertNull(actualReadableProductOptionValue.getCode());
    assertNull(actualReadableProductOptionValue.getImage());
    assertNull(actualReadableProductOptionValue.getName());
    assertEquals(0, actualReadableProductOptionValue.getSortOrder());
    assertEquals(0, actualReadableProductOptionValue.getOrder());
    assertEquals(0L, actualReadableProductOptionValue.getId().longValue());
    assertFalse(actualReadableProductOptionValue.isDefaultValue());
    assertSame(description, actualDescription);
  }
}
