package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductNameDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductName}
   *   <li>{@link ReadableProductName#setName(String)}
   *   <li>{@link ReadableProductName#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductName.<init>()",
    "String ReadableProductName.getName()",
    "void ReadableProductName.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductName actualReadableProductName = new ReadableProductName();
    actualReadableProductName.setName("Name");

    // Assert
    assertEquals("Name", actualReadableProductName.getName());
    assertNull(actualReadableProductName.getProductSpecifications());
    assertNull(actualReadableProductName.getCreationDate());
    assertNull(actualReadableProductName.getDateAvailable());
    assertNull(actualReadableProductName.getRefSku());
    assertNull(actualReadableProductName.getSku());
    assertNull(actualReadableProductName.getPrice());
    assertEquals(-1, actualReadableProductName.getQuantityOrderMaximum());
    assertEquals(0, actualReadableProductName.getQuantity());
    assertEquals(0, actualReadableProductName.getRatingCount());
    assertEquals(0, actualReadableProductName.getRentalDuration());
    assertEquals(0, actualReadableProductName.getRentalPeriod());
    assertEquals(0, actualReadableProductName.getSortOrder());
    assertEquals(0.0d, actualReadableProductName.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualReadableProductName.getId().longValue());
    assertEquals(1, actualReadableProductName.getQuantityOrderMinimum());
    assertFalse(actualReadableProductName.isAvailable());
    assertFalse(actualReadableProductName.isProductShipeable());
    assertFalse(actualReadableProductName.isPreOrder());
    assertFalse(actualReadableProductName.isProductIsFree());
    assertFalse(actualReadableProductName.isProductVirtual());
    assertTrue(actualReadableProductName.isVisible());
  }
}
