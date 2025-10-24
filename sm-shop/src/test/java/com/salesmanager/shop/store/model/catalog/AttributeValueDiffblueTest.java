package com.salesmanager.shop.store.model.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AttributeValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link AttributeValue}
   *   <li>{@link AttributeValue#setDefaultAttribute(boolean)}
   *   <li>{@link AttributeValue#setDescription(String)}
   *   <li>{@link AttributeValue#setImage(String)}
   *   <li>{@link AttributeValue#setName(String)}
   *   <li>{@link AttributeValue#setPrice(String)}
   *   <li>{@link AttributeValue#setSortOrder(int)}
   *   <li>{@link AttributeValue#getDescription()}
   *   <li>{@link AttributeValue#getImage()}
   *   <li>{@link AttributeValue#getName()}
   *   <li>{@link AttributeValue#getPrice()}
   *   <li>{@link AttributeValue#getSortOrder()}
   *   <li>{@link AttributeValue#isDefaultAttribute()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AttributeValue.<init>()",
    "String AttributeValue.getDescription()",
    "String AttributeValue.getImage()",
    "String AttributeValue.getName()",
    "String AttributeValue.getPrice()",
    "int AttributeValue.getSortOrder()",
    "boolean AttributeValue.isDefaultAttribute()",
    "void AttributeValue.setDefaultAttribute(boolean)",
    "void AttributeValue.setDescription(String)",
    "void AttributeValue.setImage(String)",
    "void AttributeValue.setName(String)",
    "void AttributeValue.setPrice(String)",
    "void AttributeValue.setSortOrder(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AttributeValue actualAttributeValue = new AttributeValue();
    actualAttributeValue.setDefaultAttribute(true);
    actualAttributeValue.setDescription("The characteristics of someone or something");
    actualAttributeValue.setImage("Image");
    actualAttributeValue.setName("Name");
    actualAttributeValue.setPrice("Price");
    actualAttributeValue.setSortOrder(1);
    String actualDescription = actualAttributeValue.getDescription();
    String actualImage = actualAttributeValue.getImage();
    String actualName = actualAttributeValue.getName();
    String actualPrice = actualAttributeValue.getPrice();
    int actualSortOrder = actualAttributeValue.getSortOrder();
    boolean actualIsDefaultAttributeResult = actualAttributeValue.isDefaultAttribute();

    // Assert
    assertEquals("Image", actualImage);
    assertEquals("Name", actualName);
    assertEquals("Price", actualPrice);
    assertEquals("The characteristics of someone or something", actualDescription);
    assertNull(actualAttributeValue.getLanguage());
    assertEquals(0L, actualAttributeValue.getId().longValue());
    assertEquals(1, actualSortOrder);
    assertTrue(actualIsDefaultAttributeResult);
  }
}
