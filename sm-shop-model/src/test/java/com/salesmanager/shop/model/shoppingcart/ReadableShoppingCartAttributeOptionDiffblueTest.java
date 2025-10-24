package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShoppingCartAttributeOptionDiffblueTest {
  /**
   * Test new {@link ReadableShoppingCartAttributeOption} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ReadableShoppingCartAttributeOption}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableShoppingCartAttributeOption.<init>()"})
  public void testNewReadableShoppingCartAttributeOption() {
    // Arrange and Act
    ReadableShoppingCartAttributeOption actualReadableShoppingCartAttributeOption =
        new ReadableShoppingCartAttributeOption();

    // Assert
    assertNull(actualReadableShoppingCartAttributeOption.getCode());
    assertNull(actualReadableShoppingCartAttributeOption.getType());
    assertNull(actualReadableShoppingCartAttributeOption.getLang());
    assertNull(actualReadableShoppingCartAttributeOption.getName());
    assertEquals(0L, actualReadableShoppingCartAttributeOption.getId().longValue());
    assertFalse(actualReadableShoppingCartAttributeOption.isReadOnly());
    assertFalse(actualReadableShoppingCartAttributeOption.isVariant());
    assertTrue(actualReadableShoppingCartAttributeOption.getOptionValues().isEmpty());
  }
}
