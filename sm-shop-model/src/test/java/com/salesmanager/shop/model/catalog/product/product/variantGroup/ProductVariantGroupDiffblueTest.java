package com.salesmanager.shop.model.catalog.product.product.variantGroup;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductVariantGroupDiffblueTest {
  /**
   * Test new {@link ProductVariantGroup} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ProductVariantGroup}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductVariantGroup.<init>()"})
  public void testNewProductVariantGroup() {
    // Arrange, Act and Assert
    assertEquals(0L, new ProductVariantGroup().getId().longValue());
  }
}
