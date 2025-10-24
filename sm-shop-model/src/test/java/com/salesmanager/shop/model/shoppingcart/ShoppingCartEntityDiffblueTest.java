package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShoppingCartEntityDiffblueTest {
  /**
   * Test new {@link ShoppingCartEntity} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ShoppingCartEntity}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShoppingCartEntity.<init>()"})
  public void testNewShoppingCartEntity() {
    // Arrange and Act
    ShoppingCartEntity actualShoppingCartEntity = new ShoppingCartEntity();

    // Assert
    assertNull(actualShoppingCartEntity.getLanguage());
    assertEquals(0L, actualShoppingCartEntity.getId().longValue());
  }
}
