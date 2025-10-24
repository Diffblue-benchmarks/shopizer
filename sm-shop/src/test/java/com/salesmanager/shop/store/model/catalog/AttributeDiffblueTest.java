package com.salesmanager.shop.store.model.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Attribute}
   *   <li>{@link Attribute#setCode(String)}
   *   <li>{@link Attribute#setName(String)}
   *   <li>{@link Attribute#setReadOnlyValue(AttributeValue)}
   *   <li>{@link Attribute#setType(String)}
   *   <li>{@link Attribute#setValues(List)}
   *   <li>{@link Attribute#getCode()}
   *   <li>{@link Attribute#getName()}
   *   <li>{@link Attribute#getReadOnlyValue()}
   *   <li>{@link Attribute#getType()}
   *   <li>{@link Attribute#getValues()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Attribute.<init>()",
    "String Attribute.getCode()",
    "String Attribute.getName()",
    "AttributeValue Attribute.getReadOnlyValue()",
    "String Attribute.getType()",
    "List Attribute.getValues()",
    "void Attribute.setCode(String)",
    "void Attribute.setName(String)",
    "void Attribute.setReadOnlyValue(AttributeValue)",
    "void Attribute.setType(String)",
    "void Attribute.setValues(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Attribute actualAttribute = new Attribute();
    actualAttribute.setCode("Code");
    actualAttribute.setName("Name");
    AttributeValue readOnlyValue = new AttributeValue();
    readOnlyValue.setDefaultAttribute(true);
    readOnlyValue.setDescription("The characteristics of someone or something");
    readOnlyValue.setId(1L);
    readOnlyValue.setImage("Image");
    readOnlyValue.setLanguage("en");
    readOnlyValue.setName("Name");
    readOnlyValue.setPrice("Price");
    readOnlyValue.setSortOrder(1);
    actualAttribute.setReadOnlyValue(readOnlyValue);
    actualAttribute.setType("Type");
    ArrayList<AttributeValue> values = new ArrayList<>();
    actualAttribute.setValues(values);
    String actualCode = actualAttribute.getCode();
    String actualName = actualAttribute.getName();
    AttributeValue actualReadOnlyValue = actualAttribute.getReadOnlyValue();
    String actualType = actualAttribute.getType();
    List<AttributeValue> actualValues = actualAttribute.getValues();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Name", actualName);
    assertEquals("Type", actualType);
    assertNull(actualAttribute.getLanguage());
    assertEquals(0L, actualAttribute.getId().longValue());
    assertTrue(actualValues.isEmpty());
    assertSame(readOnlyValue, actualReadOnlyValue);
    assertSame(values, actualValues);
  }
}
