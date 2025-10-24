package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOrderProductAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderProductAttribute}
   *   <li>{@link ReadableOrderProductAttribute#setAttributeName(String)}
   *   <li>{@link ReadableOrderProductAttribute#setAttributePrice(String)}
   *   <li>{@link ReadableOrderProductAttribute#setAttributeValue(String)}
   *   <li>{@link ReadableOrderProductAttribute#getAttributeName()}
   *   <li>{@link ReadableOrderProductAttribute#getAttributePrice()}
   *   <li>{@link ReadableOrderProductAttribute#getAttributeValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderProductAttribute.<init>()",
    "String ReadableOrderProductAttribute.getAttributeName()",
    "String ReadableOrderProductAttribute.getAttributePrice()",
    "String ReadableOrderProductAttribute.getAttributeValue()",
    "void ReadableOrderProductAttribute.setAttributeName(String)",
    "void ReadableOrderProductAttribute.setAttributePrice(String)",
    "void ReadableOrderProductAttribute.setAttributeValue(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderProductAttribute actualReadableOrderProductAttribute =
        new ReadableOrderProductAttribute();
    actualReadableOrderProductAttribute.setAttributeName("Attribute Name");
    actualReadableOrderProductAttribute.setAttributePrice("Attribute Price");
    actualReadableOrderProductAttribute.setAttributeValue("42");
    String actualAttributeName = actualReadableOrderProductAttribute.getAttributeName();
    String actualAttributePrice = actualReadableOrderProductAttribute.getAttributePrice();

    // Assert
    assertEquals("42", actualReadableOrderProductAttribute.getAttributeValue());
    assertEquals("Attribute Name", actualAttributeName);
    assertEquals("Attribute Price", actualAttributePrice);
    assertEquals(0L, actualReadableOrderProductAttribute.getId().longValue());
  }
}
