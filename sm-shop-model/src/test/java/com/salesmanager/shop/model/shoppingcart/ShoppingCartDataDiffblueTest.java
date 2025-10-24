package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.order.total.OrderTotal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShoppingCartDataDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ShoppingCartData#setCode(String)}
   *   <li>{@link ShoppingCartData#setMessage(String)}
   *   <li>{@link ShoppingCartData#setOrderId(Long)}
   *   <li>{@link ShoppingCartData#setQuantity(int)}
   *   <li>{@link ShoppingCartData#setShoppingCartItems(List)}
   *   <li>{@link ShoppingCartData#setSubTotal(String)}
   *   <li>{@link ShoppingCartData#setTotal(String)}
   *   <li>{@link ShoppingCartData#setTotals(List)}
   *   <li>{@link ShoppingCartData#setUnavailables(List)}
   *   <li>{@link ShoppingCartData#getCode()}
   *   <li>{@link ShoppingCartData#getMessage()}
   *   <li>{@link ShoppingCartData#getOrderId()}
   *   <li>{@link ShoppingCartData#getQuantity()}
   *   <li>{@link ShoppingCartData#getShoppingCartItems()}
   *   <li>{@link ShoppingCartData#getSubTotal()}
   *   <li>{@link ShoppingCartData#getTotal()}
   *   <li>{@link ShoppingCartData#getTotals()}
   *   <li>{@link ShoppingCartData#getUnavailables()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String ShoppingCartData.getCode()",
    "String ShoppingCartData.getMessage()",
    "Long ShoppingCartData.getOrderId()",
    "int ShoppingCartData.getQuantity()",
    "List ShoppingCartData.getShoppingCartItems()",
    "String ShoppingCartData.getSubTotal()",
    "String ShoppingCartData.getTotal()",
    "List ShoppingCartData.getTotals()",
    "List ShoppingCartData.getUnavailables()",
    "void ShoppingCartData.setCode(String)",
    "void ShoppingCartData.setMessage(String)",
    "void ShoppingCartData.setOrderId(Long)",
    "void ShoppingCartData.setQuantity(int)",
    "void ShoppingCartData.setShoppingCartItems(List)",
    "void ShoppingCartData.setSubTotal(String)",
    "void ShoppingCartData.setTotal(String)",
    "void ShoppingCartData.setTotals(List)",
    "void ShoppingCartData.setUnavailables(List)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ShoppingCartData shoppingCartData = new ShoppingCartData();

    // Act
    shoppingCartData.setCode("Code");
    shoppingCartData.setMessage("Not all who wander are lost");
    shoppingCartData.setOrderId(1L);
    shoppingCartData.setQuantity(1);
    ArrayList<ShoppingCartItem> shoppingCartItems = new ArrayList<>();
    shoppingCartData.setShoppingCartItems(shoppingCartItems);
    shoppingCartData.setSubTotal("Sub Total");
    shoppingCartData.setTotal("Total");
    ArrayList<OrderTotal> totals = new ArrayList<>();
    shoppingCartData.setTotals(totals);
    ArrayList<ShoppingCartItem> unavailables = new ArrayList<>();
    shoppingCartData.setUnavailables(unavailables);
    String actualCode = shoppingCartData.getCode();
    String actualMessage = shoppingCartData.getMessage();
    Long actualOrderId = shoppingCartData.getOrderId();
    int actualQuantity = shoppingCartData.getQuantity();
    List<ShoppingCartItem> actualShoppingCartItems = shoppingCartData.getShoppingCartItems();
    String actualSubTotal = shoppingCartData.getSubTotal();
    String actualTotal = shoppingCartData.getTotal();
    List<OrderTotal> actualTotals = shoppingCartData.getTotals();
    List<ShoppingCartItem> actualUnavailables = shoppingCartData.getUnavailables();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Not all who wander are lost", actualMessage);
    assertEquals("Sub Total", actualSubTotal);
    assertEquals("Total", actualTotal);
    assertEquals(1, actualQuantity);
    assertEquals(1L, actualOrderId.longValue());
    assertTrue(actualShoppingCartItems.isEmpty());
    assertTrue(actualTotals.isEmpty());
    assertTrue(actualUnavailables.isEmpty());
    assertSame(shoppingCartItems, actualShoppingCartItems);
    assertSame(totals, actualTotals);
    assertSame(unavailables, actualUnavailables);
  }
}
