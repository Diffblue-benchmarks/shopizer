package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductAttribute}
   *   <li>{@link ReadableProductAttribute#setAttributeValues(List)}
   *   <li>{@link ReadableProductAttribute#setCode(String)}
   *   <li>{@link ReadableProductAttribute#setLang(String)}
   *   <li>{@link ReadableProductAttribute#setName(String)}
   *   <li>{@link ReadableProductAttribute#setType(String)}
   *   <li>{@link ReadableProductAttribute#getAttributeValues()}
   *   <li>{@link ReadableProductAttribute#getCode()}
   *   <li>{@link ReadableProductAttribute#getLang()}
   *   <li>{@link ReadableProductAttribute#getName()}
   *   <li>{@link ReadableProductAttribute#getType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductAttribute.<init>()",
    "List ReadableProductAttribute.getAttributeValues()",
    "String ReadableProductAttribute.getCode()",
    "String ReadableProductAttribute.getLang()",
    "String ReadableProductAttribute.getName()",
    "String ReadableProductAttribute.getType()",
    "void ReadableProductAttribute.setAttributeValues(List)",
    "void ReadableProductAttribute.setCode(String)",
    "void ReadableProductAttribute.setLang(String)",
    "void ReadableProductAttribute.setName(String)",
    "void ReadableProductAttribute.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductAttribute actualReadableProductAttribute = new ReadableProductAttribute();
    ArrayList<ReadableProductAttributeValue> attributeValues = new ArrayList<>();
    actualReadableProductAttribute.setAttributeValues(attributeValues);
    actualReadableProductAttribute.setCode("Code");
    actualReadableProductAttribute.setLang("Lang");
    actualReadableProductAttribute.setName("Name");
    actualReadableProductAttribute.setType("Type");
    List<ReadableProductAttributeValue> actualAttributeValues =
        actualReadableProductAttribute.getAttributeValues();
    String actualCode = actualReadableProductAttribute.getCode();
    String actualLang = actualReadableProductAttribute.getLang();
    String actualName = actualReadableProductAttribute.getName();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Lang", actualLang);
    assertEquals("Name", actualName);
    assertEquals("Type", actualReadableProductAttribute.getType());
    assertEquals(0, actualReadableProductAttribute.getSortOrder());
    assertEquals(0L, actualReadableProductAttribute.getId().longValue());
    assertFalse(actualReadableProductAttribute.isAttributeDefault());
    assertFalse(actualReadableProductAttribute.isAttributeDisplayOnly());
    assertTrue(actualAttributeValues.isEmpty());
    assertSame(attributeValues, actualAttributeValues);
  }
}
