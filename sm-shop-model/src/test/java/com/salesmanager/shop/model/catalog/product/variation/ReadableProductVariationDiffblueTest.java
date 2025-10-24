package com.salesmanager.shop.model.catalog.product.variation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOptionValue;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductVariationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductVariation}
   *   <li>{@link ReadableProductVariation#setOption(ReadableProductOption)}
   *   <li>{@link ReadableProductVariation#setOptionValue(ReadableProductOptionValue)}
   *   <li>{@link ReadableProductVariation#getOption()}
   *   <li>{@link ReadableProductVariation#getOptionValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductVariation.<init>()",
    "ReadableProductOption ReadableProductVariation.getOption()",
    "ReadableProductOptionValue ReadableProductVariation.getOptionValue()",
    "void ReadableProductVariation.setOption(ReadableProductOption)",
    "void ReadableProductVariation.setOptionValue(ReadableProductOptionValue)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductVariation actualReadableProductVariation = new ReadableProductVariation();
    ReadableProductOption option = new ReadableProductOption();
    option.setCode("Code");
    option.setId(1L);
    option.setLang("Lang");
    option.setName("Name");
    option.setOptionValues(new ArrayList<>());
    option.setReadOnly(true);
    option.setType("Type");
    option.setVariant(true);
    actualReadableProductVariation.setOption(option);
    ReadableProductOptionValue optionValue = new ReadableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription("The characteristics of someone or something");
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);
    actualReadableProductVariation.setOptionValue(optionValue);
    ReadableProductOption actualOption = actualReadableProductVariation.getOption();
    ReadableProductOptionValue actualOptionValue = actualReadableProductVariation.getOptionValue();

    // Assert
    assertNull(actualReadableProductVariation.getCode());
    assertNull(actualReadableProductVariation.getDate());
    assertEquals(0, actualReadableProductVariation.getSortOrder());
    assertEquals(0L, actualReadableProductVariation.getId().longValue());
    assertFalse(actualReadableProductVariation.isDefaultValue());
    assertSame(option, actualOption);
    assertSame(optionValue, actualOptionValue);
  }
}
