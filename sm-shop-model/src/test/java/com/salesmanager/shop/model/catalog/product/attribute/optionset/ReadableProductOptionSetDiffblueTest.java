package com.salesmanager.shop.model.catalog.product.attribute.optionset;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOptionValue;
import com.salesmanager.shop.model.catalog.product.type.ReadableProductType;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductOptionSetDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductOptionSet}
   *   <li>{@link ReadableProductOptionSet#setOption(ReadableProductOption)}
   *   <li>{@link ReadableProductOptionSet#setProductTypes(List)}
   *   <li>{@link ReadableProductOptionSet#setValues(List)}
   *   <li>{@link ReadableProductOptionSet#getOption()}
   *   <li>{@link ReadableProductOptionSet#getProductTypes()}
   *   <li>{@link ReadableProductOptionSet#getValues()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductOptionSet.<init>()",
    "ReadableProductOption ReadableProductOptionSet.getOption()",
    "List ReadableProductOptionSet.getProductTypes()",
    "List ReadableProductOptionSet.getValues()",
    "void ReadableProductOptionSet.setOption(ReadableProductOption)",
    "void ReadableProductOptionSet.setProductTypes(List)",
    "void ReadableProductOptionSet.setValues(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductOptionSet actualReadableProductOptionSet = new ReadableProductOptionSet();
    ReadableProductOption option = new ReadableProductOption();
    option.setCode("Code");
    option.setId(1L);
    option.setLang("Lang");
    option.setName("Name");
    option.setOptionValues(new ArrayList<>());
    option.setReadOnly(true);
    option.setType("Type");
    option.setVariant(true);
    actualReadableProductOptionSet.setOption(option);
    ArrayList<ReadableProductType> productTypes = new ArrayList<>();
    actualReadableProductOptionSet.setProductTypes(productTypes);
    ArrayList<ReadableProductOptionValue> values = new ArrayList<>();
    actualReadableProductOptionSet.setValues(values);
    ReadableProductOption actualOption = actualReadableProductOptionSet.getOption();
    List<ReadableProductType> actualProductTypes = actualReadableProductOptionSet.getProductTypes();
    List<ReadableProductOptionValue> actualValues = actualReadableProductOptionSet.getValues();

    // Assert
    assertNull(actualReadableProductOptionSet.getId());
    assertNull(actualReadableProductOptionSet.getCode());
    assertFalse(actualReadableProductOptionSet.isReadOnly());
    assertTrue(actualProductTypes.isEmpty());
    assertTrue(actualValues.isEmpty());
    assertSame(option, actualOption);
    assertSame(productTypes, actualProductTypes);
    assertSame(values, actualValues);
  }
}
