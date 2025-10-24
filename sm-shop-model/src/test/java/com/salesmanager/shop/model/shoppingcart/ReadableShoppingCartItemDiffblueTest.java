package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOptionValue;
import com.salesmanager.shop.model.catalog.product.variation.ReadableProductVariation;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShoppingCartItemDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableShoppingCartItem}
   *   <li>{@link ReadableShoppingCartItem#setCartItemattributes(List)}
   *   <li>{@link ReadableShoppingCartItem#setDisplaySubTotal(String)}
   *   <li>{@link ReadableShoppingCartItem#setSubTotal(BigDecimal)}
   *   <li>{@link ReadableShoppingCartItem#setVariant(ReadableProductVariation)}
   *   <li>{@link ReadableShoppingCartItem#setVariantValue(ReadableProductVariation)}
   *   <li>{@link ReadableShoppingCartItem#getCartItemattributes()}
   *   <li>{@link ReadableShoppingCartItem#getDisplaySubTotal()}
   *   <li>{@link ReadableShoppingCartItem#getSubTotal()}
   *   <li>{@link ReadableShoppingCartItem#getVariant()}
   *   <li>{@link ReadableShoppingCartItem#getVariantValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableShoppingCartItem.<init>()",
    "List ReadableShoppingCartItem.getCartItemattributes()",
    "String ReadableShoppingCartItem.getDisplaySubTotal()",
    "BigDecimal ReadableShoppingCartItem.getSubTotal()",
    "ReadableProductVariation ReadableShoppingCartItem.getVariant()",
    "ReadableProductVariation ReadableShoppingCartItem.getVariantValue()",
    "void ReadableShoppingCartItem.setCartItemattributes(List)",
    "void ReadableShoppingCartItem.setDisplaySubTotal(String)",
    "void ReadableShoppingCartItem.setSubTotal(BigDecimal)",
    "void ReadableShoppingCartItem.setVariant(ReadableProductVariation)",
    "void ReadableShoppingCartItem.setVariantValue(ReadableProductVariation)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableShoppingCartItem actualReadableShoppingCartItem = new ReadableShoppingCartItem();
    ArrayList<ReadableShoppingCartAttribute> cartItemattributes = new ArrayList<>();
    actualReadableShoppingCartItem.setCartItemattributes(cartItemattributes);
    actualReadableShoppingCartItem.setDisplaySubTotal("Display Sub Total");
    BigDecimal subTotal = new BigDecimal("2.3");
    actualReadableShoppingCartItem.setSubTotal(subTotal);
    ReadableProductOption option = new ReadableProductOption();
    option.setCode("Code");
    option.setId(1L);
    option.setLang("Lang");
    option.setName("Name");
    option.setOptionValues(new ArrayList<>());
    option.setReadOnly(true);
    option.setType("Type");
    option.setVariant(true);
    ReadableProductOptionValue optionValue = new ReadableProductOptionValue();
    optionValue.setCode("Code");
    optionValue.setDefaultValue(true);
    optionValue.setDescription("The characteristics of someone or something");
    optionValue.setId(1L);
    optionValue.setImage("Image");
    optionValue.setName("Name");
    optionValue.setPrice("Price");
    optionValue.setSortOrder(1);
    ReadableProductVariation variant = new ReadableProductVariation();
    variant.setCode("Code");
    variant.setDate("2020-03-01");
    variant.setDefaultValue(true);
    variant.setId(1L);
    variant.setOption(option);
    variant.setOptionValue(optionValue);
    variant.setSortOrder(1);
    actualReadableShoppingCartItem.setVariant(variant);
    ReadableProductOption option2 = new ReadableProductOption();
    option2.setCode("Code");
    option2.setId(1L);
    option2.setLang("Lang");
    option2.setName("Name");
    option2.setOptionValues(new ArrayList<>());
    option2.setReadOnly(true);
    option2.setType("Type");
    option2.setVariant(true);
    ReadableProductOptionValue optionValue2 = new ReadableProductOptionValue();
    optionValue2.setCode("Code");
    optionValue2.setDefaultValue(true);
    optionValue2.setDescription("The characteristics of someone or something");
    optionValue2.setId(1L);
    optionValue2.setImage("Image");
    optionValue2.setName("Name");
    optionValue2.setPrice("Price");
    optionValue2.setSortOrder(1);
    ReadableProductVariation variantValue = new ReadableProductVariation();
    variantValue.setCode("Code");
    variantValue.setDate("2020-03-01");
    variantValue.setDefaultValue(true);
    variantValue.setId(1L);
    variantValue.setOption(option2);
    variantValue.setOptionValue(optionValue2);
    variantValue.setSortOrder(1);
    actualReadableShoppingCartItem.setVariantValue(variantValue);
    List<ReadableShoppingCartAttribute> actualCartItemattributes =
        actualReadableShoppingCartItem.getCartItemattributes();
    String actualDisplaySubTotal = actualReadableShoppingCartItem.getDisplaySubTotal();
    BigDecimal actualSubTotal = actualReadableShoppingCartItem.getSubTotal();
    ReadableProductVariation actualVariant = actualReadableShoppingCartItem.getVariant();
    ReadableProductVariation actualVariantValue = actualReadableShoppingCartItem.getVariantValue();

    // Assert
    assertEquals("0", actualReadableShoppingCartItem.getFinalPrice());
    assertEquals("Display Sub Total", actualDisplaySubTotal);
    assertNull(actualReadableShoppingCartItem.getImage());
    assertNull(actualReadableShoppingCartItem.getProductPrice());
    assertNull(actualReadableShoppingCartItem.getProductSpecifications());
    assertNull(actualReadableShoppingCartItem.getDescription());
    assertNull(actualReadableShoppingCartItem.getCreationDate());
    assertNull(actualReadableShoppingCartItem.getDateAvailable());
    assertNull(actualReadableShoppingCartItem.getOriginalPrice());
    assertNull(actualReadableShoppingCartItem.getRefSku());
    assertNull(actualReadableShoppingCartItem.getSku());
    assertNull(actualReadableShoppingCartItem.getPrice());
    assertNull(actualReadableShoppingCartItem.getImages());
    assertEquals(-1, actualReadableShoppingCartItem.getQuantityOrderMaximum());
    assertEquals(0, actualReadableShoppingCartItem.getQuantity());
    assertEquals(0, actualReadableShoppingCartItem.getRatingCount());
    assertEquals(0, actualReadableShoppingCartItem.getRentalDuration());
    assertEquals(0, actualReadableShoppingCartItem.getRentalPeriod());
    assertEquals(0, actualReadableShoppingCartItem.getSortOrder());
    assertEquals(0.0d, actualReadableShoppingCartItem.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualReadableShoppingCartItem.getId().longValue());
    assertEquals(1, actualReadableShoppingCartItem.getQuantityOrderMinimum());
    assertFalse(actualReadableShoppingCartItem.isAvailable());
    assertFalse(actualReadableShoppingCartItem.isProductShipeable());
    assertFalse(actualReadableShoppingCartItem.isPreOrder());
    assertFalse(actualReadableShoppingCartItem.isProductIsFree());
    assertFalse(actualReadableShoppingCartItem.isProductVirtual());
    assertTrue(actualReadableShoppingCartItem.isVisible());
    assertTrue(actualCartItemattributes.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualSubTotal);
    assertSame(variant, actualVariant);
    assertSame(variantValue, actualVariantValue);
    assertSame(subTotal, actualSubTotal);
    assertSame(cartItemattributes, actualCartItemattributes);
  }
}
