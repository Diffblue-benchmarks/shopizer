package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShoppingCartAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableShoppingCartAttribute}
   *   <li>{@link ReadableShoppingCartAttribute#setOption(ReadableShoppingCartAttributeOption)}
   *   <li>{@link
   *       ReadableShoppingCartAttribute#setOptionValue(ReadableShoppingCartAttributeOptionValue)}
   *   <li>{@link ReadableShoppingCartAttribute#getOption()}
   *   <li>{@link ReadableShoppingCartAttribute#getOptionValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableShoppingCartAttribute.<init>()",
    "ReadableShoppingCartAttributeOption ReadableShoppingCartAttribute.getOption()",
    "ReadableShoppingCartAttributeOptionValue ReadableShoppingCartAttribute.getOptionValue()",
    "void ReadableShoppingCartAttribute.setOption(ReadableShoppingCartAttributeOption)",
    "void ReadableShoppingCartAttribute.setOptionValue(ReadableShoppingCartAttributeOptionValue)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableShoppingCartAttribute actualReadableShoppingCartAttribute =
        new ReadableShoppingCartAttribute();
    ReadableShoppingCartAttributeOption option = new ReadableShoppingCartAttributeOption();
    actualReadableShoppingCartAttribute.setOption(option);
    ReadableShoppingCartAttributeOptionValue optionValue =
        new ReadableShoppingCartAttributeOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription("The characteristics of someone or something");
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);
    actualReadableShoppingCartAttribute.setOptionValue(optionValue);
    ReadableShoppingCartAttributeOption actualOption =
        actualReadableShoppingCartAttribute.getOption();
    ReadableShoppingCartAttributeOptionValue actualOptionValue =
        actualReadableShoppingCartAttribute.getOptionValue();

    // Assert
    assertNull(actualReadableShoppingCartAttribute.getLanguage());
    assertEquals(0L, actualReadableShoppingCartAttribute.getId().longValue());
    assertSame(option, actualOption);
    assertSame(optionValue, actualOptionValue);
  }
}
