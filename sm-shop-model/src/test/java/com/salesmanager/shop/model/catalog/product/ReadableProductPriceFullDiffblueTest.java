package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductPriceFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductPriceFull}
   *   <li>{@link ReadableProductPriceFull#setDescriptions(List)}
   *   <li>{@link ReadableProductPriceFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductPriceFull.<init>()",
    "List ReadableProductPriceFull.getDescriptions()",
    "void ReadableProductPriceFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductPriceFull actualReadableProductPriceFull = new ReadableProductPriceFull();
    ArrayList<ProductPriceDescription> descriptions = new ArrayList<>();
    actualReadableProductPriceFull.setDescriptions(descriptions);
    List<ProductPriceDescription> actualDescriptions =
        actualReadableProductPriceFull.getDescriptions();

    // Assert
    assertNull(actualReadableProductPriceFull.getDescription());
    assertNull(actualReadableProductPriceFull.getFinalPrice());
    assertNull(actualReadableProductPriceFull.getOriginalPrice());
    assertEquals(0L, actualReadableProductPriceFull.getId().longValue());
    assertFalse(actualReadableProductPriceFull.isDefaultPrice());
    assertFalse(actualReadableProductPriceFull.isDiscounted());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
