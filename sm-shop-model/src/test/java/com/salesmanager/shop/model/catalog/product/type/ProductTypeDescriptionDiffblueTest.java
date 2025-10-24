package com.salesmanager.shop.model.catalog.product.type;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductTypeDescriptionDiffblueTest {
  /**
   * Test new {@link ProductTypeDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ProductTypeDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductTypeDescription.<init>()"})
  public void testNewProductTypeDescription() {
    // Arrange and Act
    ProductTypeDescription actualProductTypeDescription = new ProductTypeDescription();

    // Assert
    assertNull(actualProductTypeDescription.getDescription());
    assertNull(actualProductTypeDescription.getFriendlyUrl());
    assertNull(actualProductTypeDescription.getHighlights());
    assertNull(actualProductTypeDescription.getKeyWords());
    assertNull(actualProductTypeDescription.getMetaDescription());
    assertNull(actualProductTypeDescription.getName());
    assertNull(actualProductTypeDescription.getTitle());
    assertNull(actualProductTypeDescription.getLanguage());
    assertEquals(0L, actualProductTypeDescription.getId().longValue());
  }
}
