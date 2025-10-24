package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionDescription;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductOptionFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOptionFull}
   *   <li>{@link ReadableProductOptionFull#setDescriptions(List)}
   *   <li>{@link ReadableProductOptionFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOptionFull.<init>()",
    "List ReadableProductOptionFull.getDescriptions()",
    "void ReadableProductOptionFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOptionFull actualReadableProductOptionFull = new ReadableProductOptionFull();
    ArrayList<ProductOptionDescription> descriptions = new ArrayList<>();
    actualReadableProductOptionFull.setDescriptions(descriptions);
    List<ProductOptionDescription> actualDescriptions =
        actualReadableProductOptionFull.getDescriptions();

    // Assert
    assertNull(actualReadableProductOptionFull.getDescription());
    assertNull(actualReadableProductOptionFull.getType());
    assertNull(actualReadableProductOptionFull.getCode());
    assertEquals(0, actualReadableProductOptionFull.getOrder());
    assertEquals(0L, actualReadableProductOptionFull.getId().longValue());
    assertFalse(actualReadableProductOptionFull.isReadOnly());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
