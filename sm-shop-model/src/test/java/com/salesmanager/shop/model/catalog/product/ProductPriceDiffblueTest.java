package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductPriceDiffblueTest {
  /**
   * Test new {@link ProductPrice} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ProductPrice}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductPrice.<init>()"})
  public void testNewProductPrice() {
    // Arrange, Act and Assert
    assertEquals(0L, new ProductPrice().getId().longValue());
  }
}
