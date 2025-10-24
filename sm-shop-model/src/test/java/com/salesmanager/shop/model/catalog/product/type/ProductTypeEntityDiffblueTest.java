package com.salesmanager.shop.model.catalog.product.type;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductTypeEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductTypeEntity}
   *   <li>{@link ProductTypeEntity#setAllowAddToCart(boolean)}
   *   <li>{@link ProductTypeEntity#setCode(String)}
   *   <li>{@link ProductTypeEntity#setVisible(boolean)}
   *   <li>{@link ProductTypeEntity#getCode()}
   *   <li>{@link ProductTypeEntity#isAllowAddToCart()}
   *   <li>{@link ProductTypeEntity#isVisible()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductTypeEntity.<init>()",
    "String ProductTypeEntity.getCode()",
    "boolean ProductTypeEntity.isAllowAddToCart()",
    "boolean ProductTypeEntity.isVisible()",
    "void ProductTypeEntity.setAllowAddToCart(boolean)",
    "void ProductTypeEntity.setCode(String)",
    "void ProductTypeEntity.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductTypeEntity actualProductTypeEntity = new ProductTypeEntity();
    actualProductTypeEntity.setAllowAddToCart(true);
    actualProductTypeEntity.setCode("Code");
    actualProductTypeEntity.setVisible(true);
    String actualCode = actualProductTypeEntity.getCode();
    boolean actualIsAllowAddToCartResult = actualProductTypeEntity.isAllowAddToCart();
    boolean actualIsVisibleResult = actualProductTypeEntity.isVisible();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(0L, actualProductTypeEntity.getId().longValue());
    assertTrue(actualIsAllowAddToCartResult);
    assertTrue(actualIsVisibleResult);
  }
}
