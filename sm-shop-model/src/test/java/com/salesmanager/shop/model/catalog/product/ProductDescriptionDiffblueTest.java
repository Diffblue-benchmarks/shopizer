package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductDescriptionDiffblueTest {
  /**
   * Test new {@link ProductDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ProductDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductDescription.<init>()"})
  public void testNewProductDescription() {
    // Arrange and Act
    ProductDescription actualProductDescription = new ProductDescription();

    // Assert
    assertNull(actualProductDescription.getDescription());
    assertNull(actualProductDescription.getFriendlyUrl());
    assertNull(actualProductDescription.getHighlights());
    assertNull(actualProductDescription.getKeyWords());
    assertNull(actualProductDescription.getMetaDescription());
    assertNull(actualProductDescription.getName());
    assertNull(actualProductDescription.getTitle());
    assertNull(actualProductDescription.getLanguage());
    assertEquals(0L, actualProductDescription.getId().longValue());
  }
}
