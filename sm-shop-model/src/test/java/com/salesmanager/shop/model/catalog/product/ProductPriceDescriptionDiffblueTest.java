package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductPriceDescriptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductPriceDescription}
   *   <li>{@link ProductPriceDescription#setPriceAppender(String)}
   *   <li>{@link ProductPriceDescription#getPriceAppender()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPriceDescription.<init>()",
    "String ProductPriceDescription.getPriceAppender()",
    "void ProductPriceDescription.setPriceAppender(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductPriceDescription actualProductPriceDescription = new ProductPriceDescription();
    actualProductPriceDescription.setPriceAppender("Price Appender");

    // Assert
    assertEquals("Price Appender", actualProductPriceDescription.getPriceAppender());
    assertNull(actualProductPriceDescription.getDescription());
    assertNull(actualProductPriceDescription.getFriendlyUrl());
    assertNull(actualProductPriceDescription.getHighlights());
    assertNull(actualProductPriceDescription.getKeyWords());
    assertNull(actualProductPriceDescription.getMetaDescription());
    assertNull(actualProductPriceDescription.getName());
    assertNull(actualProductPriceDescription.getTitle());
    assertNull(actualProductPriceDescription.getLanguage());
    assertEquals(0L, actualProductPriceDescription.getId().longValue());
  }
}
