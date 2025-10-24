package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductAttributeValueDescriptionDiffblueTest {
  /**
   * Test new {@link ProductAttributeValueDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ProductAttributeValueDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductAttributeValueDescription.<init>()"})
  public void testNewProductAttributeValueDescription() {
    // Arrange and Act
    ProductAttributeValueDescription actualProductAttributeValueDescription =
        new ProductAttributeValueDescription();

    // Assert
    assertNull(actualProductAttributeValueDescription.getDescription());
    assertNull(actualProductAttributeValueDescription.getFriendlyUrl());
    assertNull(actualProductAttributeValueDescription.getHighlights());
    assertNull(actualProductAttributeValueDescription.getKeyWords());
    assertNull(actualProductAttributeValueDescription.getMetaDescription());
    assertNull(actualProductAttributeValueDescription.getName());
    assertNull(actualProductAttributeValueDescription.getTitle());
    assertNull(actualProductAttributeValueDescription.getLanguage());
    assertEquals(0L, actualProductAttributeValueDescription.getId().longValue());
  }
}
