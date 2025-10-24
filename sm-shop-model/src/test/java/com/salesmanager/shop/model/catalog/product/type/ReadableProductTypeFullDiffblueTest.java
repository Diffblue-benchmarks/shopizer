package com.salesmanager.shop.model.catalog.product.type;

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

public class ReadableProductTypeFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductTypeFull}
   *   <li>{@link ReadableProductTypeFull#setDescriptions(List)}
   *   <li>{@link ReadableProductTypeFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductTypeFull.<init>()",
    "List ReadableProductTypeFull.getDescriptions()",
    "void ReadableProductTypeFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductTypeFull actualReadableProductTypeFull = new ReadableProductTypeFull();
    ArrayList<ProductTypeDescription> descriptions = new ArrayList<>();
    actualReadableProductTypeFull.setDescriptions(descriptions);
    List<ProductTypeDescription> actualDescriptions =
        actualReadableProductTypeFull.getDescriptions();

    // Assert
    assertNull(actualReadableProductTypeFull.getDescription());
    assertNull(actualReadableProductTypeFull.getCode());
    assertEquals(0L, actualReadableProductTypeFull.getId().longValue());
    assertFalse(actualReadableProductTypeFull.isAllowAddToCart());
    assertFalse(actualReadableProductTypeFull.isVisible());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
