package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductPriceDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductPrice}
   *   <li>{@link ReadableProductPrice#setDefaultPrice(boolean)}
   *   <li>{@link ReadableProductPrice#setDescription(ProductPriceDescription)}
   *   <li>{@link ReadableProductPrice#setDiscounted(boolean)}
   *   <li>{@link ReadableProductPrice#setFinalPrice(String)}
   *   <li>{@link ReadableProductPrice#setOriginalPrice(String)}
   *   <li>{@link ReadableProductPrice#getDescription()}
   *   <li>{@link ReadableProductPrice#getFinalPrice()}
   *   <li>{@link ReadableProductPrice#getOriginalPrice()}
   *   <li>{@link ReadableProductPrice#isDefaultPrice()}
   *   <li>{@link ReadableProductPrice#isDiscounted()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductPrice.<init>()",
    "ProductPriceDescription ReadableProductPrice.getDescription()",
    "String ReadableProductPrice.getFinalPrice()",
    "String ReadableProductPrice.getOriginalPrice()",
    "boolean ReadableProductPrice.isDefaultPrice()",
    "boolean ReadableProductPrice.isDiscounted()",
    "void ReadableProductPrice.setDefaultPrice(boolean)",
    "void ReadableProductPrice.setDescription(ProductPriceDescription)",
    "void ReadableProductPrice.setDiscounted(boolean)",
    "void ReadableProductPrice.setFinalPrice(String)",
    "void ReadableProductPrice.setOriginalPrice(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductPrice actualReadableProductPrice = new ReadableProductPrice();
    actualReadableProductPrice.setDefaultPrice(true);
    ProductPriceDescription description = new ProductPriceDescription();
    description.setDescription("The characteristics of someone or something");
    description.setFriendlyUrl("https://example.org/example");
    description.setHighlights("Highlights");
    description.setId(1L);
    description.setKeyWords("Key Words");
    description.setLanguage("en");
    description.setMetaDescription("Meta Description");
    description.setName("Name");
    description.setPriceAppender("Price Appender");
    description.setTitle("Dr");
    actualReadableProductPrice.setDescription(description);
    actualReadableProductPrice.setDiscounted(true);
    actualReadableProductPrice.setFinalPrice("Final Price");
    actualReadableProductPrice.setOriginalPrice("Original Price");
    ProductPriceDescription actualDescription = actualReadableProductPrice.getDescription();
    String actualFinalPrice = actualReadableProductPrice.getFinalPrice();
    String actualOriginalPrice = actualReadableProductPrice.getOriginalPrice();
    boolean actualIsDefaultPriceResult = actualReadableProductPrice.isDefaultPrice();
    boolean actualIsDiscountedResult = actualReadableProductPrice.isDiscounted();

    // Assert
    assertEquals("Final Price", actualFinalPrice);
    assertEquals("Original Price", actualOriginalPrice);
    assertEquals(0L, actualReadableProductPrice.getId().longValue());
    assertTrue(actualIsDefaultPriceResult);
    assertTrue(actualIsDiscountedResult);
    assertSame(description, actualDescription);
  }
}
