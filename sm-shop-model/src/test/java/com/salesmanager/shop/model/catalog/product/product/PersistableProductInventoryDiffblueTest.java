package com.salesmanager.shop.model.catalog.product.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import java.math.BigDecimal;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableProductInventoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableProductInventory}
   *   <li>{@link PersistableProductInventory#setPrice(PersistableProductPrice)}
   *   <li>{@link PersistableProductInventory#setQuantity(int)}
   *   <li>{@link PersistableProductInventory#setSku(String)}
   *   <li>{@link PersistableProductInventory#getPrice()}
   *   <li>{@link PersistableProductInventory#getQuantity()}
   *   <li>{@link PersistableProductInventory#getSku()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableProductInventory.<init>()",
    "PersistableProductPrice PersistableProductInventory.getPrice()",
    "int PersistableProductInventory.getQuantity()",
    "String PersistableProductInventory.getSku()",
    "void PersistableProductInventory.setPrice(PersistableProductPrice)",
    "void PersistableProductInventory.setQuantity(int)",
    "void PersistableProductInventory.setSku(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableProductInventory actualPersistableProductInventory =
        new PersistableProductInventory();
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
    actualPersistableProductInventory.setPrice(price);
    actualPersistableProductInventory.setQuantity(1);
    actualPersistableProductInventory.setSku("Sku");
    PersistableProductPrice actualPrice = actualPersistableProductInventory.getPrice();
    int actualQuantity = actualPersistableProductInventory.getQuantity();

    // Assert
    assertEquals("Sku", actualPersistableProductInventory.getSku());
    assertEquals(1, actualQuantity);
    assertSame(price, actualPrice);
  }
}
