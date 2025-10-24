package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShoppingCartAttributeOptionValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableShoppingCartAttributeOptionValue}
   *   <li>{@link ReadableShoppingCartAttributeOptionValue#setName(String)}
   *   <li>{@link ReadableShoppingCartAttributeOptionValue#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableShoppingCartAttributeOptionValue.<init>()",
    "String ReadableShoppingCartAttributeOptionValue.getName()",
    "void ReadableShoppingCartAttributeOptionValue.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableShoppingCartAttributeOptionValue actualReadableShoppingCartAttributeOptionValue =
        new ReadableShoppingCartAttributeOptionValue();
    actualReadableShoppingCartAttributeOptionValue.setName("Name");

    // Assert
    assertEquals("Name", actualReadableShoppingCartAttributeOptionValue.getName());
    assertNull(actualReadableShoppingCartAttributeOptionValue.getCode());
    assertNull(actualReadableShoppingCartAttributeOptionValue.getDescription());
    assertNull(actualReadableShoppingCartAttributeOptionValue.getImage());
    assertNull(actualReadableShoppingCartAttributeOptionValue.getPrice());
    assertEquals(0, actualReadableShoppingCartAttributeOptionValue.getSortOrder());
    assertEquals(0L, actualReadableShoppingCartAttributeOptionValue.getId().longValue());
    assertFalse(actualReadableShoppingCartAttributeOptionValue.isDefaultValue());
  }
}
