package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductAttributeValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductAttributeValue}
   *   <li>{@link ReadableProductAttributeValue#setDescription(String)}
   *   <li>{@link ReadableProductAttributeValue#setLang(String)}
   *   <li>{@link ReadableProductAttributeValue#setName(String)}
   *   <li>{@link ReadableProductAttributeValue#getDescription()}
   *   <li>{@link ReadableProductAttributeValue#getLang()}
   *   <li>{@link ReadableProductAttributeValue#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductAttributeValue.<init>()",
    "String ReadableProductAttributeValue.getDescription()",
    "String ReadableProductAttributeValue.getLang()",
    "String ReadableProductAttributeValue.getName()",
    "void ReadableProductAttributeValue.setDescription(String)",
    "void ReadableProductAttributeValue.setLang(String)",
    "void ReadableProductAttributeValue.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductAttributeValue actualReadableProductAttributeValue =
        new ReadableProductAttributeValue();
    actualReadableProductAttributeValue.setDescription(
        "The characteristics of someone or something");
    actualReadableProductAttributeValue.setLang("Lang");
    actualReadableProductAttributeValue.setName("Name");
    String actualDescription = actualReadableProductAttributeValue.getDescription();
    String actualLang = actualReadableProductAttributeValue.getLang();

    // Assert
    assertEquals("Lang", actualLang);
    assertEquals("Name", actualReadableProductAttributeValue.getName());
    assertEquals("The characteristics of someone or something", actualDescription);
    assertNull(actualReadableProductAttributeValue.getCode());
    assertNull(actualReadableProductAttributeValue.getImage());
    assertEquals(0, actualReadableProductAttributeValue.getSortOrder());
    assertEquals(0L, actualReadableProductAttributeValue.getId().longValue());
    assertFalse(actualReadableProductAttributeValue.isDefaultValue());
  }
}
