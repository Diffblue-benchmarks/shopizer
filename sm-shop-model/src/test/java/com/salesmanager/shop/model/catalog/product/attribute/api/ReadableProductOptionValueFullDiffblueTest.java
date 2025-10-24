package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionValueDescription;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductOptionValueFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOptionValueFull}
   *   <li>{@link ReadableProductOptionValueFull#setDescriptions(List)}
   *   <li>{@link ReadableProductOptionValueFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOptionValueFull.<init>()",
    "List ReadableProductOptionValueFull.getDescriptions()",
    "void ReadableProductOptionValueFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOptionValueFull actualReadableProductOptionValueFull =
        new ReadableProductOptionValueFull();
    ArrayList<ProductOptionValueDescription> descriptions = new ArrayList<>();
    actualReadableProductOptionValueFull.setDescriptions(descriptions);
    List<ProductOptionValueDescription> actualDescriptions =
        actualReadableProductOptionValueFull.getDescriptions();

    // Assert
    assertNull(actualReadableProductOptionValueFull.getDescription());
    assertNull(actualReadableProductOptionValueFull.getCode());
    assertNull(actualReadableProductOptionValueFull.getImage());
    assertNull(actualReadableProductOptionValueFull.getName());
    assertNull(actualReadableProductOptionValueFull.getPrice());
    assertEquals(0, actualReadableProductOptionValueFull.getSortOrder());
    assertEquals(0, actualReadableProductOptionValueFull.getOrder());
    assertEquals(0L, actualReadableProductOptionValueFull.getId().longValue());
    assertFalse(actualReadableProductOptionValueFull.isDefaultValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
