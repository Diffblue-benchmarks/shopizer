package com.salesmanager.shop.model.catalog.product.product.variant;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductVariantDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductVariant}
   *   <li>{@link ProductVariant#setAvailable(boolean)}
   *   <li>{@link ProductVariant#setDateAvailable(String)}
   *   <li>{@link ProductVariant#setDefaultSelection(boolean)}
   *   <li>{@link ProductVariant#setProductId(Long)}
   *   <li>{@link ProductVariant#setSku(String)}
   *   <li>{@link ProductVariant#setSortOrder(int)}
   *   <li>{@link ProductVariant#setStore(String)}
   *   <li>{@link ProductVariant#getDateAvailable()}
   *   <li>{@link ProductVariant#getProductId()}
   *   <li>{@link ProductVariant#getSku()}
   *   <li>{@link ProductVariant#getSortOrder()}
   *   <li>{@link ProductVariant#getStore()}
   *   <li>{@link ProductVariant#isAvailable()}
   *   <li>{@link ProductVariant#isDefaultSelection()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariant.<init>()",
    "String ProductVariant.getDateAvailable()",
    "Long ProductVariant.getProductId()",
    "String ProductVariant.getSku()",
    "int ProductVariant.getSortOrder()",
    "String ProductVariant.getStore()",
    "boolean ProductVariant.isAvailable()",
    "boolean ProductVariant.isDefaultSelection()",
    "void ProductVariant.setAvailable(boolean)",
    "void ProductVariant.setDateAvailable(String)",
    "void ProductVariant.setDefaultSelection(boolean)",
    "void ProductVariant.setProductId(Long)",
    "void ProductVariant.setSku(String)",
    "void ProductVariant.setSortOrder(int)",
    "void ProductVariant.setStore(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductVariant actualProductVariant = new ProductVariant();
    actualProductVariant.setAvailable(true);
    actualProductVariant.setDateAvailable("2020-03-01");
    actualProductVariant.setDefaultSelection(true);
    actualProductVariant.setProductId(1L);
    actualProductVariant.setSku("Sku");
    actualProductVariant.setSortOrder(1);
    actualProductVariant.setStore("Store");
    String actualDateAvailable = actualProductVariant.getDateAvailable();
    Long actualProductId = actualProductVariant.getProductId();
    String actualSku = actualProductVariant.getSku();
    int actualSortOrder = actualProductVariant.getSortOrder();
    String actualStore = actualProductVariant.getStore();
    boolean actualIsAvailableResult = actualProductVariant.isAvailable();
    boolean actualIsDefaultSelectionResult = actualProductVariant.isDefaultSelection();

    // Assert
    assertEquals("2020-03-01", actualDateAvailable);
    assertEquals("Sku", actualSku);
    assertEquals("Store", actualStore);
    assertNull(actualProductVariant.getCreationDate());
    assertEquals(0L, actualProductVariant.getId().longValue());
    assertEquals(1, actualSortOrder);
    assertEquals(1L, actualProductId.longValue());
    assertFalse(actualProductVariant.isProductShipeable());
    assertTrue(actualProductVariant.isVisible());
    assertTrue(actualIsAvailableResult);
    assertTrue(actualIsDefaultSelectionResult);
  }
}
