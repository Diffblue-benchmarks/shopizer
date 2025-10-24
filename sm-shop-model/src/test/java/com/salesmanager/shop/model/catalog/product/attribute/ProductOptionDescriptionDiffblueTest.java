package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductOptionDescriptionDiffblueTest {
  /**
   * Test new {@link ProductOptionDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ProductOptionDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductOptionDescription.<init>()"})
  public void testNewProductOptionDescription() {
    // Arrange and Act
    ProductOptionDescription actualProductOptionDescription = new ProductOptionDescription();

    // Assert
    assertNull(actualProductOptionDescription.getDescription());
    assertNull(actualProductOptionDescription.getFriendlyUrl());
    assertNull(actualProductOptionDescription.getHighlights());
    assertNull(actualProductOptionDescription.getKeyWords());
    assertNull(actualProductOptionDescription.getMetaDescription());
    assertNull(actualProductOptionDescription.getName());
    assertNull(actualProductOptionDescription.getTitle());
    assertNull(actualProductOptionDescription.getLanguage());
    assertEquals(0L, actualProductOptionDescription.getId().longValue());
  }
}
