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

public class ReadableProductFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductFull}
   *   <li>{@link ReadableProductFull#setDescriptions(List)}
   *   <li>{@link ReadableProductFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductFull.<init>()",
    "List ReadableProductFull.getDescriptions()",
    "void ReadableProductFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductFull actualReadableProductFull = new ReadableProductFull();
    ArrayList<ProductDescription> descriptions = new ArrayList<>();
    actualReadableProductFull.setDescriptions(descriptions);
    List<ProductDescription> actualDescriptions = actualReadableProductFull.getDescriptions();

    // Assert
    assertEquals("0", actualReadableProductFull.getFinalPrice());
    assertNull(actualReadableProductFull.getManufacturer());
    assertNull(actualReadableProductFull.getDescription());
    assertNull(actualReadableProductFull.getImage());
    assertNull(actualReadableProductFull.getProductPrice());
    assertNull(actualReadableProductFull.getOwner());
    assertNull(actualReadableProductFull.getProductSpecifications());
    assertNull(actualReadableProductFull.getType());
    assertNull(actualReadableProductFull.getCreationDate());
    assertNull(actualReadableProductFull.getDateAvailable());
    assertNull(actualReadableProductFull.getOriginalPrice());
    assertNull(actualReadableProductFull.getRefSku());
    assertNull(actualReadableProductFull.getSku());
    assertNull(actualReadableProductFull.getPrice());
    assertEquals(-1, actualReadableProductFull.getQuantityOrderMaximum());
    assertEquals(0, actualReadableProductFull.getQuantity());
    assertEquals(0, actualReadableProductFull.getRatingCount());
    assertEquals(0, actualReadableProductFull.getRentalDuration());
    assertEquals(0, actualReadableProductFull.getRentalPeriod());
    assertEquals(0, actualReadableProductFull.getSortOrder());
    assertEquals(0.0d, actualReadableProductFull.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualReadableProductFull.getId().longValue());
    assertEquals(1, actualReadableProductFull.getQuantityOrderMinimum());
    assertFalse(actualReadableProductFull.isAvailable());
    assertFalse(actualReadableProductFull.isProductShipeable());
    assertFalse(actualReadableProductFull.isCanBePurchased());
    assertFalse(actualReadableProductFull.isDiscounted());
    assertFalse(actualReadableProductFull.isPreOrder());
    assertFalse(actualReadableProductFull.isProductIsFree());
    assertFalse(actualReadableProductFull.isProductVirtual());
    assertTrue(actualReadableProductFull.isVisible());
    assertTrue(actualReadableProductFull.getAttributes().isEmpty());
    assertTrue(actualReadableProductFull.getCategories().isEmpty());
    assertTrue(actualReadableProductFull.getImages().isEmpty());
    assertTrue(actualReadableProductFull.getOptions().isEmpty());
    assertTrue(actualReadableProductFull.getProperties().isEmpty());
    assertTrue(actualReadableProductFull.getVariants().isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
