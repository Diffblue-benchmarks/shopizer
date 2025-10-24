package com.salesmanager.shop.model.catalog.product.attribute.api;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionDescription;
import com.salesmanager.shop.model.catalog.product.attribute.ProductOptionValueDescription;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductAttributeEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductAttributeEntity}
   *   <li>{@link ReadableProductAttributeEntity#setOption(ReadableProductOptionEntity)}
   *   <li>{@link ReadableProductAttributeEntity#setOptionValue(ReadableProductOptionValue)}
   *   <li>{@link ReadableProductAttributeEntity#setProductAttributePrice(String)}
   *   <li>{@link ReadableProductAttributeEntity#setProductAttributeUnformattedPrice(String)}
   *   <li>{@link ReadableProductAttributeEntity#setProductAttributeWeight(String)}
   *   <li>{@link ReadableProductAttributeEntity#getOption()}
   *   <li>{@link ReadableProductAttributeEntity#getOptionValue()}
   *   <li>{@link ReadableProductAttributeEntity#getProductAttributePrice()}
   *   <li>{@link ReadableProductAttributeEntity#getProductAttributeUnformattedPrice()}
   *   <li>{@link ReadableProductAttributeEntity#getProductAttributeWeight()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductAttributeEntity.<init>()",
    "ReadableProductOptionEntity ReadableProductAttributeEntity.getOption()",
    "ReadableProductOptionValue ReadableProductAttributeEntity.getOptionValue()",
    "String ReadableProductAttributeEntity.getProductAttributePrice()",
    "String ReadableProductAttributeEntity.getProductAttributeUnformattedPrice()",
    "String ReadableProductAttributeEntity.getProductAttributeWeight()",
    "void ReadableProductAttributeEntity.setOption(ReadableProductOptionEntity)",
    "void ReadableProductAttributeEntity.setOptionValue(ReadableProductOptionValue)",
    "void ReadableProductAttributeEntity.setProductAttributePrice(String)",
    "void ReadableProductAttributeEntity.setProductAttributeUnformattedPrice(String)",
    "void ReadableProductAttributeEntity.setProductAttributeWeight(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductAttributeEntity actualReadableProductAttributeEntity =
        new ReadableProductAttributeEntity();
    ReadableProductOptionEntity option = new ReadableProductOptionEntity();
    option.setCode("Code");
    option.setDescription(new ProductOptionDescription());
    option.setId(1L);
    option.setOrder(1);
    option.setReadOnly(true);
    option.setType("Type");
    actualReadableProductAttributeEntity.setOption(option);
    ReadableProductOptionValue optionValue = new ReadableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription(new ProductOptionValueDescription());
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setOrder(1);
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);
    actualReadableProductAttributeEntity.setOptionValue(optionValue);
    actualReadableProductAttributeEntity.setProductAttributePrice("Product Attribute Price");
    actualReadableProductAttributeEntity.setProductAttributeUnformattedPrice(
        "Product Attribute Unformatted Price");
    actualReadableProductAttributeEntity.setProductAttributeWeight("Product Attribute Weight");
    ReadableProductOptionEntity actualOption = actualReadableProductAttributeEntity.getOption();
    ReadableProductOptionValue actualOptionValue =
        actualReadableProductAttributeEntity.getOptionValue();
    String actualProductAttributePrice =
        actualReadableProductAttributeEntity.getProductAttributePrice();
    String actualProductAttributeUnformattedPrice =
        actualReadableProductAttributeEntity.getProductAttributeUnformattedPrice();

    // Assert
    assertEquals("Product Attribute Price", actualProductAttributePrice);
    assertEquals("Product Attribute Unformatted Price", actualProductAttributeUnformattedPrice);
    assertEquals(
        "Product Attribute Weight",
        actualReadableProductAttributeEntity.getProductAttributeWeight());
    assertEquals(0, actualReadableProductAttributeEntity.getSortOrder());
    assertEquals(0L, actualReadableProductAttributeEntity.getId().longValue());
    assertFalse(actualReadableProductAttributeEntity.isAttributeDefault());
    assertFalse(actualReadableProductAttributeEntity.isAttributeDisplayOnly());
    assertSame(option, actualOption);
    assertSame(optionValue, actualOptionValue);
  }
}
