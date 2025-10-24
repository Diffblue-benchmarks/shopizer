package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductOptionValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOptionValue}
   *   <li>{@link ReadableProductOptionValue#setDescription(String)}
   *   <li>{@link ReadableProductOptionValue#setImage(String)}
   *   <li>{@link ReadableProductOptionValue#setPrice(String)}
   *   <li>{@link ReadableProductOptionValue#getDescription()}
   *   <li>{@link ReadableProductOptionValue#getImage()}
   *   <li>{@link ReadableProductOptionValue#getPrice()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOptionValue.<init>()",
    "String ReadableProductOptionValue.getDescription()",
    "String ReadableProductOptionValue.getImage()",
    "String ReadableProductOptionValue.getPrice()",
    "void ReadableProductOptionValue.setDescription(String)",
    "void ReadableProductOptionValue.setImage(String)",
    "void ReadableProductOptionValue.setPrice(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOptionValue actualReadableProductOptionValue = new ReadableProductOptionValue();
    actualReadableProductOptionValue.setDescription("The characteristics of someone or something");
    actualReadableProductOptionValue.setImage("Image");
    actualReadableProductOptionValue.setPrice("Price");
    String actualDescription = actualReadableProductOptionValue.getDescription();
    String actualImage = actualReadableProductOptionValue.getImage();

    // Assert
    assertEquals("Image", actualImage);
    assertEquals("Price", actualReadableProductOptionValue.getPrice());
    assertEquals("The characteristics of someone or something", actualDescription);
    assertNull(actualReadableProductOptionValue.getCode());
    assertNull(actualReadableProductOptionValue.getName());
    assertEquals(0, actualReadableProductOptionValue.getSortOrder());
    assertEquals(0L, actualReadableProductOptionValue.getId().longValue());
    assertFalse(actualReadableProductOptionValue.isDefaultValue());
  }
}
