package com.salesmanager.core.business.services.shoppingcart;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShoppingCartCalculationServiceImplDiffblueTest {
  /**
   * Test {@link ShoppingCartCalculationServiceImpl#getShoppingCartService()}.
   *
   * <p>Method under test: {@link ShoppingCartCalculationServiceImpl#getShoppingCartService()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.business.services.shoppingcart.ShoppingCartService ShoppingCartCalculationServiceImpl.getShoppingCartService()"
  })
  public void testGetShoppingCartService() {
    // Arrange, Act and Assert
    assertNull(new ShoppingCartCalculationServiceImpl().getShoppingCartService());
  }
}
