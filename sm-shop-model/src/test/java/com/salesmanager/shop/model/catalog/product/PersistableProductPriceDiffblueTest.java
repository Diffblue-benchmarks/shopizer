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

public class PersistableProductPriceDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductPrice}
   *   <li>{@link PersistableProductPrice#setDescriptions(List)}
   *   <li>{@link PersistableProductPrice#setProductAvailabilityId(Long)}
   *   <li>{@link PersistableProductPrice#setSku(String)}
   *   <li>{@link PersistableProductPrice#getDescriptions()}
   *   <li>{@link PersistableProductPrice#getProductAvailabilityId()}
   *   <li>{@link PersistableProductPrice#getSku()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductPrice.<init>()",
    "List PersistableProductPrice.getDescriptions()",
    "Long PersistableProductPrice.getProductAvailabilityId()",
    "String PersistableProductPrice.getSku()",
    "void PersistableProductPrice.setDescriptions(List)",
    "void PersistableProductPrice.setProductAvailabilityId(Long)",
    "void PersistableProductPrice.setSku(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductPrice actualPersistableProductPrice = new PersistableProductPrice();
    ArrayList<ProductPriceDescription> descriptions = new ArrayList<>();
    actualPersistableProductPrice.setDescriptions(descriptions);
    actualPersistableProductPrice.setProductAvailabilityId(1L);
    actualPersistableProductPrice.setSku("Sku");
    List<ProductPriceDescription> actualDescriptions =
        actualPersistableProductPrice.getDescriptions();
    Long actualProductAvailabilityId = actualPersistableProductPrice.getProductAvailabilityId();

    // Assert
    assertEquals("Sku", actualPersistableProductPrice.getSku());
    assertNull(actualPersistableProductPrice.getDiscountEndDate());
    assertNull(actualPersistableProductPrice.getDiscountStartDate());
    assertNull(actualPersistableProductPrice.getDiscountedPrice());
    assertNull(actualPersistableProductPrice.getPrice());
    assertEquals(0L, actualPersistableProductPrice.getId().longValue());
    assertEquals(1L, actualProductAvailabilityId.longValue());
    assertFalse(actualPersistableProductPrice.isDiscounted());
    assertTrue(actualPersistableProductPrice.isDefaultPrice());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
