package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductOptionValueDescriptionDiffblueTest {
  /**
   * Test new {@link ProductOptionValueDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ProductOptionValueDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductOptionValueDescription.<init>()"})
  public void testNewProductOptionValueDescription() {
    // Arrange and Act
    ProductOptionValueDescription actualProductOptionValueDescription =
        new ProductOptionValueDescription();

    // Assert
    assertNull(actualProductOptionValueDescription.getDescription());
    assertNull(actualProductOptionValueDescription.getFriendlyUrl());
    assertNull(actualProductOptionValueDescription.getHighlights());
    assertNull(actualProductOptionValueDescription.getKeyWords());
    assertNull(actualProductOptionValueDescription.getMetaDescription());
    assertNull(actualProductOptionValueDescription.getName());
    assertNull(actualProductOptionValueDescription.getTitle());
    assertNull(actualProductOptionValueDescription.getLanguage());
    assertEquals(0L, actualProductOptionValueDescription.getId().longValue());
  }
}
