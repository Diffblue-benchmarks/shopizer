package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOption;
import com.salesmanager.shop.model.catalog.product.attribute.ReadableProductOptionValue;
import com.salesmanager.shop.model.catalog.product.product.variant.ReadableProductVariant;
import com.salesmanager.shop.model.catalog.product.variation.ReadableProductVariation;
import com.salesmanager.shop.model.order.total.ReadableOrderTotal;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShoppingCartDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableShoppingCart}
   *   <li>{@link ReadableShoppingCart#setCode(String)}
   *   <li>{@link ReadableShoppingCart#setCustomer(Long)}
   *   <li>{@link ReadableShoppingCart#setDisplaySubTotal(String)}
   *   <li>{@link ReadableShoppingCart#setDisplayTotal(String)}
   *   <li>{@link ReadableShoppingCart#setOrder(Long)}
   *   <li>{@link ReadableShoppingCart#setProducts(List)}
   *   <li>{@link ReadableShoppingCart#setPromoCode(String)}
   *   <li>{@link ReadableShoppingCart#setQuantity(int)}
   *   <li>{@link ReadableShoppingCart#setSubtotal(BigDecimal)}
   *   <li>{@link ReadableShoppingCart#setTotal(BigDecimal)}
   *   <li>{@link ReadableShoppingCart#setTotals(List)}
   *   <li>{@link ReadableShoppingCart#setVariant(ReadableProductVariant)}
   *   <li>{@link ReadableShoppingCart#getCode()}
   *   <li>{@link ReadableShoppingCart#getCustomer()}
   *   <li>{@link ReadableShoppingCart#getDisplaySubTotal()}
   *   <li>{@link ReadableShoppingCart#getDisplayTotal()}
   *   <li>{@link ReadableShoppingCart#getOrder()}
   *   <li>{@link ReadableShoppingCart#getProducts()}
   *   <li>{@link ReadableShoppingCart#getPromoCode()}
   *   <li>{@link ReadableShoppingCart#getQuantity()}
   *   <li>{@link ReadableShoppingCart#getSubtotal()}
   *   <li>{@link ReadableShoppingCart#getTotal()}
   *   <li>{@link ReadableShoppingCart#getTotals()}
   *   <li>{@link ReadableShoppingCart#getVariant()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableShoppingCart.<init>()",
    "String ReadableShoppingCart.getCode()",
    "Long ReadableShoppingCart.getCustomer()",
    "String ReadableShoppingCart.getDisplaySubTotal()",
    "String ReadableShoppingCart.getDisplayTotal()",
    "Long ReadableShoppingCart.getOrder()",
    "List ReadableShoppingCart.getProducts()",
    "String ReadableShoppingCart.getPromoCode()",
    "int ReadableShoppingCart.getQuantity()",
    "BigDecimal ReadableShoppingCart.getSubtotal()",
    "BigDecimal ReadableShoppingCart.getTotal()",
    "List ReadableShoppingCart.getTotals()",
    "ReadableProductVariant ReadableShoppingCart.getVariant()",
    "void ReadableShoppingCart.setCode(String)",
    "void ReadableShoppingCart.setCustomer(Long)",
    "void ReadableShoppingCart.setDisplaySubTotal(String)",
    "void ReadableShoppingCart.setDisplayTotal(String)",
    "void ReadableShoppingCart.setOrder(Long)",
    "void ReadableShoppingCart.setProducts(List)",
    "void ReadableShoppingCart.setPromoCode(String)",
    "void ReadableShoppingCart.setQuantity(int)",
    "void ReadableShoppingCart.setSubtotal(BigDecimal)",
    "void ReadableShoppingCart.setTotal(BigDecimal)",
    "void ReadableShoppingCart.setTotals(List)",
    "void ReadableShoppingCart.setVariant(ReadableProductVariant)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableShoppingCart actualReadableShoppingCart = new ReadableShoppingCart();
    actualReadableShoppingCart.setCode("Code");
    actualReadableShoppingCart.setCustomer(1L);
    actualReadableShoppingCart.setDisplaySubTotal("Display Sub Total");
    actualReadableShoppingCart.setDisplayTotal("Display Total");
    actualReadableShoppingCart.setOrder(1L);
    ArrayList<ReadableShoppingCartItem> products = new ArrayList<>();
    actualReadableShoppingCart.setProducts(products);
    actualReadableShoppingCart.setPromoCode("Promo Code");
    actualReadableShoppingCart.setQuantity(1);
    BigDecimal subtotal = new BigDecimal("2.3");
    actualReadableShoppingCart.setSubtotal(subtotal);
    BigDecimal total = new BigDecimal("2.3");
    actualReadableShoppingCart.setTotal(total);
    ArrayList<ReadableOrderTotal> totals = new ArrayList<>();
    actualReadableShoppingCart.setTotals(totals);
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
    ReadableProductVariation variation = new ReadableProductVariation();
    variation.setCode("Code");
    variation.setDate("2020-03-01");
    variation.setDefaultValue(true);
    variation.setId(1L);
    variation.setOption(option);
    variation.setOptionValue(optionValue);
    variation.setSortOrder(1);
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
    ReadableProductVariation variationValue = new ReadableProductVariation();
    variationValue.setCode("Code");
    variationValue.setDate("2020-03-01");
    variationValue.setDefaultValue(true);
    variationValue.setId(1L);
    variationValue.setOption(option2);
    variationValue.setOptionValue(optionValue2);
    variationValue.setSortOrder(1);
    ReadableProductVariant variant = new ReadableProductVariant();
    variant.setAvailable(true);
    variant.setCode("Code");
    variant.setCreationDate("2020-03-01");
    variant.setDateAvailable("2020-03-01");
    variant.setDefaultSelection(true);
    variant.setId(1L);
    variant.setImages(new ArrayList<>());
    variant.setInventory(new ArrayList<>());
    variant.setProductId(1L);
    variant.setProductShipeable(true);
    variant.setSku("Sku");
    variant.setSortOrder(1);
    variant.setStore("Store");
    variant.setVariation(variation);
    variant.setVariationValue(variationValue);
    variant.setVisible(true);
    actualReadableShoppingCart.setVariant(variant);
    String actualCode = actualReadableShoppingCart.getCode();
    Long actualCustomer = actualReadableShoppingCart.getCustomer();
    String actualDisplaySubTotal = actualReadableShoppingCart.getDisplaySubTotal();
    String actualDisplayTotal = actualReadableShoppingCart.getDisplayTotal();
    Long actualOrder = actualReadableShoppingCart.getOrder();
    List<ReadableShoppingCartItem> actualProducts = actualReadableShoppingCart.getProducts();
    String actualPromoCode = actualReadableShoppingCart.getPromoCode();
    int actualQuantity = actualReadableShoppingCart.getQuantity();
    BigDecimal actualSubtotal = actualReadableShoppingCart.getSubtotal();
    BigDecimal actualTotal = actualReadableShoppingCart.getTotal();
    List<ReadableOrderTotal> actualTotals = actualReadableShoppingCart.getTotals();
    ReadableProductVariant actualVariant = actualReadableShoppingCart.getVariant();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Display Sub Total", actualDisplaySubTotal);
    assertEquals("Display Total", actualDisplayTotal);
    assertEquals("Promo Code", actualPromoCode);
    assertNull(actualReadableShoppingCart.getLanguage());
    assertEquals(0L, actualReadableShoppingCart.getId().longValue());
    assertEquals(1, actualQuantity);
    assertEquals(1L, actualCustomer.longValue());
    assertEquals(1L, actualOrder.longValue());
    assertTrue(actualProducts.isEmpty());
    assertTrue(actualTotals.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualSubtotal);
    assertEquals(new BigDecimal("2.3"), actualTotal);
    assertSame(variant, actualVariant);
    assertSame(subtotal, actualSubtotal);
    assertSame(total, actualTotal);
    assertSame(products, actualProducts);
    assertSame(totals, actualTotals);
  }
}
