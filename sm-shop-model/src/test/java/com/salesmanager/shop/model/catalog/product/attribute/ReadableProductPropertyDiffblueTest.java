package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductPropertyDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductProperty}
   *   <li>{@link ReadableProductProperty#setProperty(ReadableProductOption)}
   *   <li>{@link ReadableProductProperty#setPropertyValue(ReadableProductPropertyValue)}
   *   <li>{@link ReadableProductProperty#getProperty()}
   *   <li>{@link ReadableProductProperty#getPropertyValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductProperty.<init>()",
    "ReadableProductOption ReadableProductProperty.getProperty()",
    "ReadableProductPropertyValue ReadableProductProperty.getPropertyValue()",
    "void ReadableProductProperty.setProperty(ReadableProductOption)",
    "void ReadableProductProperty.setPropertyValue(ReadableProductPropertyValue)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductProperty actualReadableProductProperty = new ReadableProductProperty();
    ReadableProductOption property = new ReadableProductOption();
    property.setCode("Code");
    property.setId(1L);
    property.setLang("Lang");
    property.setName("Name");
    property.setOptionValues(new ArrayList<>());
    property.setReadOnly(true);
    property.setType("Type");
    property.setVariant(true);
    actualReadableProductProperty.setProperty(property);
    ReadableProductPropertyValue propertyValue = new ReadableProductPropertyValue();
    propertyValue.setCode("Code");
    propertyValue.setDefaultValue(true);
    propertyValue.setId(1L);
    propertyValue.setImage("Image");
    propertyValue.setName("Name");
    propertyValue.setSortOrder(1);
    propertyValue.setValues(new ArrayList<>());
    actualReadableProductProperty.setPropertyValue(propertyValue);
    ReadableProductOption actualProperty = actualReadableProductProperty.getProperty();
    ReadableProductPropertyValue actualPropertyValue =
        actualReadableProductProperty.getPropertyValue();

    // Assert
    assertNull(actualReadableProductProperty.getCode());
    assertNull(actualReadableProductProperty.getType());
    assertEquals(0L, actualReadableProductProperty.getId().longValue());
    assertFalse(actualReadableProductProperty.isReadOnly());
    assertSame(property, actualProperty);
    assertSame(propertyValue, actualPropertyValue);
  }
}
