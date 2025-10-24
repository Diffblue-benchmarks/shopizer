package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductAttributeDiffblueTest {
  /**
   * Test new {@link ProductAttribute} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ProductAttribute}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductAttribute.<init>()"})
  public void testNewProductAttribute() {
    // Arrange, Act and Assert
    assertEquals(0L, new ProductAttribute().getId().longValue());
  }
}
