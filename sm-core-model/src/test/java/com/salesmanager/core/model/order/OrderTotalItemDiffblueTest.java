package com.salesmanager.core.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderTotalItemDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderTotalItem}
   *   <li>{@link OrderTotalItem#setItemCode(String)}
   *   <li>{@link OrderTotalItem#setItemPrice(BigDecimal)}
   *   <li>{@link OrderTotalItem#getItemCode()}
   *   <li>{@link OrderTotalItem#getItemPrice()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderTotalItem.<init>()",
    "String OrderTotalItem.getItemCode()",
    "BigDecimal OrderTotalItem.getItemPrice()",
    "void OrderTotalItem.setItemCode(String)",
    "void OrderTotalItem.setItemPrice(BigDecimal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderTotalItem actualOrderTotalItem = new OrderTotalItem();
    actualOrderTotalItem.setItemCode("Item Code");
    BigDecimal itemPrice = new BigDecimal("2.3");
    actualOrderTotalItem.setItemPrice(itemPrice);
    String actualItemCode = actualOrderTotalItem.getItemCode();
    BigDecimal actualItemPrice = actualOrderTotalItem.getItemPrice();

    // Assert
    assertEquals("Item Code", actualItemCode);
    assertEquals(new BigDecimal("2.3"), actualItemPrice);
    assertSame(itemPrice, actualItemPrice);
  }
}
