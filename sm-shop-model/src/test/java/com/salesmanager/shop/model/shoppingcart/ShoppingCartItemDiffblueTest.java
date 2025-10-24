package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShoppingCartItemDiffblueTest {
  /**
   * Test {@link ShoppingCartItem#getQuantity()}.
   *
   * <ul>
   *   <li>Given {@link ShoppingCartItem} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartItem#getQuantity()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int ShoppingCartItem.getQuantity()"})
  public void testGetQuantity_givenShoppingCartItem() {
    // Arrange, Act and Assert
    assertEquals(1, new ShoppingCartItem().getQuantity());
  }

  /**
   * Test {@link ShoppingCartItem#getQuantity()}.
   *
   * <ul>
   *   <li>Given {@link ShoppingCartItem} (default constructor) Code is {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartItem#getQuantity()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int ShoppingCartItem.getQuantity()"})
  public void testGetQuantity_givenShoppingCartItemCodeIsCode() {
    // Arrange
    ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
    shoppingCartItem.setCode("Code");
    shoppingCartItem.setId(1L);
    shoppingCartItem.setImage("Image");
    shoppingCartItem.setLanguage("en");
    shoppingCartItem.setName("Name");
    shoppingCartItem.setPrice("Price");
    shoppingCartItem.setProductPrice(new BigDecimal("2.3"));
    shoppingCartItem.setProductVirtual(true);
    shoppingCartItem.setShoppingCartAttributes(new ArrayList<>());
    shoppingCartItem.setSku("Sku");
    shoppingCartItem.setSubTotal("Sub Total");
    shoppingCartItem.setQuantity(1);

    // Act and Assert
    assertEquals(1, shoppingCartItem.getQuantity());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShoppingCartItem}
   *   <li>{@link ShoppingCartItem#setCode(String)}
   *   <li>{@link ShoppingCartItem#setImage(String)}
   *   <li>{@link ShoppingCartItem#setName(String)}
   *   <li>{@link ShoppingCartItem#setPrice(String)}
   *   <li>{@link ShoppingCartItem#setProductPrice(BigDecimal)}
   *   <li>{@link ShoppingCartItem#setProductVirtual(boolean)}
   *   <li>{@link ShoppingCartItem#setQuantity(int)}
   *   <li>{@link ShoppingCartItem#setShoppingCartAttributes(List)}
   *   <li>{@link ShoppingCartItem#setSku(String)}
   *   <li>{@link ShoppingCartItem#setSubTotal(String)}
   *   <li>{@link ShoppingCartItem#getCode()}
   *   <li>{@link ShoppingCartItem#getImage()}
   *   <li>{@link ShoppingCartItem#getName()}
   *   <li>{@link ShoppingCartItem#getPrice()}
   *   <li>{@link ShoppingCartItem#getProductPrice()}
   *   <li>{@link ShoppingCartItem#getShoppingCartAttributes()}
   *   <li>{@link ShoppingCartItem#getSku()}
   *   <li>{@link ShoppingCartItem#getSubTotal()}
   *   <li>{@link ShoppingCartItem#isProductVirtual()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShoppingCartItem.<init>()",
    "String ShoppingCartItem.getCode()",
    "String ShoppingCartItem.getImage()",
    "String ShoppingCartItem.getName()",
    "String ShoppingCartItem.getPrice()",
    "BigDecimal ShoppingCartItem.getProductPrice()",
    "List ShoppingCartItem.getShoppingCartAttributes()",
    "String ShoppingCartItem.getSku()",
    "String ShoppingCartItem.getSubTotal()",
    "boolean ShoppingCartItem.isProductVirtual()",
    "void ShoppingCartItem.setCode(String)",
    "void ShoppingCartItem.setImage(String)",
    "void ShoppingCartItem.setName(String)",
    "void ShoppingCartItem.setPrice(String)",
    "void ShoppingCartItem.setProductPrice(BigDecimal)",
    "void ShoppingCartItem.setProductVirtual(boolean)",
    "void ShoppingCartItem.setQuantity(int)",
    "void ShoppingCartItem.setShoppingCartAttributes(List)",
    "void ShoppingCartItem.setSku(String)",
    "void ShoppingCartItem.setSubTotal(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShoppingCartItem actualShoppingCartItem = new ShoppingCartItem();
    actualShoppingCartItem.setCode("Code");
    actualShoppingCartItem.setImage("Image");
    actualShoppingCartItem.setName("Name");
    actualShoppingCartItem.setPrice("Price");
    BigDecimal productPrice = new BigDecimal("2.3");
    actualShoppingCartItem.setProductPrice(productPrice);
    actualShoppingCartItem.setProductVirtual(true);
    actualShoppingCartItem.setQuantity(1);
    ArrayList<ShoppingCartAttribute> shoppingCartAttributes = new ArrayList<>();
    actualShoppingCartItem.setShoppingCartAttributes(shoppingCartAttributes);
    actualShoppingCartItem.setSku("Sku");
    actualShoppingCartItem.setSubTotal("Sub Total");
    String actualCode = actualShoppingCartItem.getCode();
    String actualImage = actualShoppingCartItem.getImage();
    String actualName = actualShoppingCartItem.getName();
    String actualPrice = actualShoppingCartItem.getPrice();
    BigDecimal actualProductPrice = actualShoppingCartItem.getProductPrice();
    List<ShoppingCartAttribute> actualShoppingCartAttributes =
        actualShoppingCartItem.getShoppingCartAttributes();
    String actualSku = actualShoppingCartItem.getSku();
    String actualSubTotal = actualShoppingCartItem.getSubTotal();
    boolean actualIsProductVirtualResult = actualShoppingCartItem.isProductVirtual();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Image", actualImage);
    assertEquals("Name", actualName);
    assertEquals("Price", actualPrice);
    assertEquals("Sku", actualSku);
    assertEquals("Sub Total", actualSubTotal);
    assertNull(actualShoppingCartItem.getLanguage());
    assertEquals(0L, actualShoppingCartItem.getId().longValue());
    assertTrue(actualIsProductVirtualResult);
    assertTrue(actualShoppingCartAttributes.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualProductPrice);
    assertSame(productPrice, actualProductPrice);
    assertSame(shoppingCartAttributes, actualShoppingCartAttributes);
  }
}
