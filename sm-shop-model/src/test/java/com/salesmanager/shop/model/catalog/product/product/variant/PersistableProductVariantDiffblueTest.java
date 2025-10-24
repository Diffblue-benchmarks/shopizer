package com.salesmanager.shop.model.catalog.product.product.variant;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import com.salesmanager.shop.model.catalog.product.product.PersistableProductInventory;
import java.math.BigDecimal;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductVariantDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductVariant}
   *   <li>{@link PersistableProductVariant#setInventory(PersistableProductInventory)}
   *   <li>{@link PersistableProductVariant#setVariation(Long)}
   *   <li>{@link PersistableProductVariant#setVariationCode(String)}
   *   <li>{@link PersistableProductVariant#setVariationValue(Long)}
   *   <li>{@link PersistableProductVariant#setVariationValueCode(String)}
   *   <li>{@link PersistableProductVariant#getInventory()}
   *   <li>{@link PersistableProductVariant#getVariation()}
   *   <li>{@link PersistableProductVariant#getVariationCode()}
   *   <li>{@link PersistableProductVariant#getVariationValue()}
   *   <li>{@link PersistableProductVariant#getVariationValueCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductVariant.<init>()",
    "PersistableProductInventory PersistableProductVariant.getInventory()",
    "Long PersistableProductVariant.getVariation()",
    "String PersistableProductVariant.getVariationCode()",
    "Long PersistableProductVariant.getVariationValue()",
    "String PersistableProductVariant.getVariationValueCode()",
    "void PersistableProductVariant.setInventory(PersistableProductInventory)",
    "void PersistableProductVariant.setVariation(Long)",
    "void PersistableProductVariant.setVariationCode(String)",
    "void PersistableProductVariant.setVariationValue(Long)",
    "void PersistableProductVariant.setVariationValueCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductVariant actualPersistableProductVariant = new PersistableProductVariant();
    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");
    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");
    actualPersistableProductVariant.setInventory(inventory);
    actualPersistableProductVariant.setVariation(1L);
    actualPersistableProductVariant.setVariationCode("Variation Code");
    actualPersistableProductVariant.setVariationValue(42L);
    actualPersistableProductVariant.setVariationValueCode("42");
    PersistableProductInventory actualInventory = actualPersistableProductVariant.getInventory();
    Long actualVariation = actualPersistableProductVariant.getVariation();
    String actualVariationCode = actualPersistableProductVariant.getVariationCode();
    Long actualVariationValue = actualPersistableProductVariant.getVariationValue();

    // Assert
    assertEquals("42", actualPersistableProductVariant.getVariationValueCode());
    assertEquals("Variation Code", actualVariationCode);
    assertNull(actualPersistableProductVariant.getProductId());
    assertNull(actualPersistableProductVariant.getCreationDate());
    assertNull(actualPersistableProductVariant.getDateAvailable());
    assertNull(actualPersistableProductVariant.getSku());
    assertNull(actualPersistableProductVariant.getStore());
    assertEquals(0, actualPersistableProductVariant.getSortOrder());
    assertEquals(0L, actualPersistableProductVariant.getId().longValue());
    assertEquals(1L, actualVariation.longValue());
    assertEquals(42L, actualVariationValue.longValue());
    assertFalse(actualPersistableProductVariant.isProductShipeable());
    assertFalse(actualPersistableProductVariant.isAvailable());
    assertFalse(actualPersistableProductVariant.isDefaultSelection());
    assertTrue(actualPersistableProductVariant.isVisible());
    assertSame(inventory, actualInventory);
  }
}
