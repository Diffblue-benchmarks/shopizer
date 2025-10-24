package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShoppingCartAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShoppingCartAttribute}
   *   <li>{@link ShoppingCartAttribute#setAttributeId(long)}
   *   <li>{@link ShoppingCartAttribute#setOptionId(long)}
   *   <li>{@link ShoppingCartAttribute#setOptionName(String)}
   *   <li>{@link ShoppingCartAttribute#setOptionValue(String)}
   *   <li>{@link ShoppingCartAttribute#setOptionValueId(long)}
   *   <li>{@link ShoppingCartAttribute#getAttributeId()}
   *   <li>{@link ShoppingCartAttribute#getOptionId()}
   *   <li>{@link ShoppingCartAttribute#getOptionName()}
   *   <li>{@link ShoppingCartAttribute#getOptionValue()}
   *   <li>{@link ShoppingCartAttribute#getOptionValueId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShoppingCartAttribute.<init>()",
    "long ShoppingCartAttribute.getAttributeId()",
    "long ShoppingCartAttribute.getOptionId()",
    "String ShoppingCartAttribute.getOptionName()",
    "String ShoppingCartAttribute.getOptionValue()",
    "long ShoppingCartAttribute.getOptionValueId()",
    "void ShoppingCartAttribute.setAttributeId(long)",
    "void ShoppingCartAttribute.setOptionId(long)",
    "void ShoppingCartAttribute.setOptionName(String)",
    "void ShoppingCartAttribute.setOptionValue(String)",
    "void ShoppingCartAttribute.setOptionValueId(long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShoppingCartAttribute actualShoppingCartAttribute = new ShoppingCartAttribute();
    actualShoppingCartAttribute.setAttributeId(1L);
    actualShoppingCartAttribute.setOptionId(1L);
    actualShoppingCartAttribute.setOptionName("Option Name");
    actualShoppingCartAttribute.setOptionValue("42");
    actualShoppingCartAttribute.setOptionValueId(1L);
    long actualAttributeId = actualShoppingCartAttribute.getAttributeId();
    long actualOptionId = actualShoppingCartAttribute.getOptionId();
    String actualOptionName = actualShoppingCartAttribute.getOptionName();
    String actualOptionValue = actualShoppingCartAttribute.getOptionValue();
    long actualOptionValueId = actualShoppingCartAttribute.getOptionValueId();

    // Assert
    assertEquals("42", actualOptionValue);
    assertEquals("Option Name", actualOptionName);
    assertNull(actualShoppingCartAttribute.getLanguage());
    assertEquals(0L, actualShoppingCartAttribute.getId().longValue());
    assertEquals(1L, actualAttributeId);
    assertEquals(1L, actualOptionId);
    assertEquals(1L, actualOptionValueId);
  }
}
