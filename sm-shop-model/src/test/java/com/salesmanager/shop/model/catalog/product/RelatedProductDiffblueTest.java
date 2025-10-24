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

public class RelatedProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link RelatedProduct}
   *   <li>{@link RelatedProduct#setRelationShipType(String)}
   *   <li>{@link RelatedProduct#getRelationShipType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void RelatedProduct.<init>()",
    "String RelatedProduct.getRelationShipType()",
    "void RelatedProduct.setRelationShipType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    RelatedProduct actualRelatedProduct = new RelatedProduct();
    actualRelatedProduct.setRelationShipType("Relation Ship Type");

    // Assert
    assertEquals("Relation Ship Type", actualRelatedProduct.getRelationShipType());
    assertNull(actualRelatedProduct.getCreationDate());
    assertNull(actualRelatedProduct.getDateAvailable());
    assertEquals(0, actualRelatedProduct.getSortOrder());
    assertEquals(0L, actualRelatedProduct.getId().longValue());
    assertFalse(actualRelatedProduct.isAvailable());
    assertFalse(actualRelatedProduct.isProductShipeable());
    assertTrue(actualRelatedProduct.isVisible());
  }
}
