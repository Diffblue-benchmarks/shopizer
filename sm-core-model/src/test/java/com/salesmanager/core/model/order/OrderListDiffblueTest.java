package com.salesmanager.core.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderList}
   *   <li>{@link OrderList#setOrders(List)}
   *   <li>{@link OrderList#getOrders()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderList.<init>()",
    "List OrderList.getOrders()",
    "void OrderList.setOrders(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderList actualOrderList = new OrderList();
    ArrayList<Order> orders = new ArrayList<>();
    actualOrderList.setOrders(orders);
    List<Order> actualOrders = actualOrderList.getOrders();

    // Assert
    assertEquals(0L, actualOrderList.getTotalCount());
    assertTrue(actualOrders.isEmpty());
    assertSame(orders, actualOrders);
  }
}
