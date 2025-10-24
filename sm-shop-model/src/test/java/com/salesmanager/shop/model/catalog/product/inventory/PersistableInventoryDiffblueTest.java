package com.salesmanager.shop.model.catalog.product.inventory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableInventoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableInventory}
   *   <li>{@link PersistableInventory#setPrices(List)}
   *   <li>{@link PersistableInventory#setProductId(Long)}
   *   <li>{@link PersistableInventory#setStore(String)}
   *   <li>{@link PersistableInventory#setVariant(Long)}
   *   <li>{@link PersistableInventory#getPrices()}
   *   <li>{@link PersistableInventory#getProductId()}
   *   <li>{@link PersistableInventory#getStore()}
   *   <li>{@link PersistableInventory#getVariant()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableInventory.<init>()",
    "List PersistableInventory.getPrices()",
    "Long PersistableInventory.getProductId()",
    "String PersistableInventory.getStore()",
    "Long PersistableInventory.getVariant()",
    "void PersistableInventory.setPrices(List)",
    "void PersistableInventory.setProductId(Long)",
    "void PersistableInventory.setStore(String)",
    "void PersistableInventory.setVariant(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableInventory actualPersistableInventory = new PersistableInventory();
    ArrayList<PersistableProductPrice> prices = new ArrayList<>();
    actualPersistableInventory.setPrices(prices);
    actualPersistableInventory.setProductId(1L);
    actualPersistableInventory.setStore("Store");
    actualPersistableInventory.setVariant(1L);
    List<PersistableProductPrice> actualPrices = actualPersistableInventory.getPrices();
    Long actualProductId = actualPersistableInventory.getProductId();
    String actualStore = actualPersistableInventory.getStore();
    Long actualVariant = actualPersistableInventory.getVariant();

    // Assert
    assertEquals("Store", actualStore);
    assertNull(actualPersistableInventory.getDateAvailable());
    assertNull(actualPersistableInventory.getOwner());
    assertNull(actualPersistableInventory.getRegion());
    assertNull(actualPersistableInventory.getRegionVariant());
    assertEquals(0, actualPersistableInventory.getProductQuantityOrderMax());
    assertEquals(0, actualPersistableInventory.getProductQuantityOrderMin());
    assertEquals(0, actualPersistableInventory.getQuantity());
    assertEquals(0L, actualPersistableInventory.getId().longValue());
    assertEquals(1L, actualProductId.longValue());
    assertEquals(1L, actualVariant.longValue());
    assertFalse(actualPersistableInventory.isAvailable());
    assertTrue(actualPrices.isEmpty());
    assertSame(prices, actualPrices);
  }
}
