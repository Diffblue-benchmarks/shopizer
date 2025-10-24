package com.salesmanager.shop.model.order.history;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderStatusHistoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderStatusHistory}
   *   <li>{@link OrderStatusHistory#setComments(String)}
   *   <li>{@link OrderStatusHistory#setOrderId(long)}
   *   <li>{@link OrderStatusHistory#setOrderStatus(String)}
   *   <li>{@link OrderStatusHistory#getComments()}
   *   <li>{@link OrderStatusHistory#getOrderId()}
   *   <li>{@link OrderStatusHistory#getOrderStatus()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderStatusHistory.<init>()",
    "String OrderStatusHistory.getComments()",
    "long OrderStatusHistory.getOrderId()",
    "String OrderStatusHistory.getOrderStatus()",
    "void OrderStatusHistory.setComments(String)",
    "void OrderStatusHistory.setOrderId(long)",
    "void OrderStatusHistory.setOrderStatus(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderStatusHistory actualOrderStatusHistory = new OrderStatusHistory();
    actualOrderStatusHistory.setComments("Comments");
    actualOrderStatusHistory.setOrderId(1L);
    actualOrderStatusHistory.setOrderStatus("Order Status");
    String actualComments = actualOrderStatusHistory.getComments();
    long actualOrderId = actualOrderStatusHistory.getOrderId();

    // Assert
    assertEquals("Comments", actualComments);
    assertEquals("Order Status", actualOrderStatusHistory.getOrderStatus());
    assertEquals(0L, actualOrderStatusHistory.getId().longValue());
    assertEquals(1L, actualOrderId);
  }
}
