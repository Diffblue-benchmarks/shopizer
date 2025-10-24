package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class LightPersistableProductDiffblueTest {
  /**
   * Test {@link LightPersistableProduct#setProductShipeable(Boolean)}.
   *
   * <p>Method under test: {@link LightPersistableProduct#setProductShipeable(Boolean)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void LightPersistableProduct.setProductShipeable(Boolean)"})
  public void testSetProductShipeable() {
    // Arrange
    LightPersistableProduct lightPersistableProduct = new LightPersistableProduct();

    // Act
    lightPersistableProduct.setProductShipeable(true);

    // Assert
    assertTrue(lightPersistableProduct.isProductShipeable());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link LightPersistableProduct}
   *   <li>{@link LightPersistableProduct#setAvailable(boolean)}
   *   <li>{@link LightPersistableProduct#setPrice(String)}
   *   <li>{@link LightPersistableProduct#setQuantity(int)}
   *   <li>{@link LightPersistableProduct#getPrice()}
   *   <li>{@link LightPersistableProduct#getQuantity()}
   *   <li>{@link LightPersistableProduct#isAvailable()}
   *   <li>{@link LightPersistableProduct#isProductShipeable()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void LightPersistableProduct.<init>()",
    "String LightPersistableProduct.getPrice()",
    "int LightPersistableProduct.getQuantity()",
    "boolean LightPersistableProduct.isAvailable()",
    "boolean LightPersistableProduct.isProductShipeable()",
    "void LightPersistableProduct.setAvailable(boolean)",
    "void LightPersistableProduct.setPrice(String)",
    "void LightPersistableProduct.setQuantity(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    LightPersistableProduct actualLightPersistableProduct = new LightPersistableProduct();
    actualLightPersistableProduct.setAvailable(true);
    actualLightPersistableProduct.setPrice("Price");
    actualLightPersistableProduct.setQuantity(1);
    String actualPrice = actualLightPersistableProduct.getPrice();
    int actualQuantity = actualLightPersistableProduct.getQuantity();
    boolean actualIsAvailableResult = actualLightPersistableProduct.isAvailable();

    // Assert
    assertEquals("Price", actualPrice);
    assertEquals(1, actualQuantity);
    assertFalse(actualLightPersistableProduct.isProductShipeable());
    assertTrue(actualIsAvailableResult);
  }
}
