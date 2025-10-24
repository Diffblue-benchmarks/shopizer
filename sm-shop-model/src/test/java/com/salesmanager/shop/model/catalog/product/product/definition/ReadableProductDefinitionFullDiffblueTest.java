package com.salesmanager.shop.model.catalog.product.product.definition;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.ProductDescription;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductDefinitionFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductDefinitionFull}
   *   <li>{@link ReadableProductDefinitionFull#setDescriptions(List)}
   *   <li>{@link ReadableProductDefinitionFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductDefinitionFull.<init>()",
    "List ReadableProductDefinitionFull.getDescriptions()",
    "void ReadableProductDefinitionFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductDefinitionFull actualReadableProductDefinitionFull =
        new ReadableProductDefinitionFull();
    ArrayList<ProductDescription> descriptions = new ArrayList<>();
    actualReadableProductDefinitionFull.setDescriptions(descriptions);
    List<ProductDescription> actualDescriptions =
        actualReadableProductDefinitionFull.getDescriptions();

    // Assert
    assertNull(actualReadableProductDefinitionFull.getManufacturer());
    assertNull(actualReadableProductDefinitionFull.getDescription());
    assertNull(actualReadableProductDefinitionFull.getInventory());
    assertNull(actualReadableProductDefinitionFull.getProductSpecifications());
    assertNull(actualReadableProductDefinitionFull.getType());
    assertNull(actualReadableProductDefinitionFull.getDateAvailable());
    assertNull(actualReadableProductDefinitionFull.getIdentifier());
    assertNull(actualReadableProductDefinitionFull.getSku());
    assertEquals(0, actualReadableProductDefinitionFull.getSortOrder());
    assertEquals(0L, actualReadableProductDefinitionFull.getId().longValue());
    assertFalse(actualReadableProductDefinitionFull.isVirtual());
    assertTrue(actualReadableProductDefinitionFull.isCanBePurchased());
    assertTrue(actualReadableProductDefinitionFull.isShipeable());
    assertTrue(actualReadableProductDefinitionFull.isVisible());
    assertTrue(actualReadableProductDefinitionFull.getCategories().isEmpty());
    assertTrue(actualReadableProductDefinitionFull.getImages().isEmpty());
    assertTrue(actualReadableProductDefinitionFull.getProperties().isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
