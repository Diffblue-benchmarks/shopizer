package com.salesmanager.shop.model.order.v0;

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

public class ReadableOrderListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderList}
   *   <li>{@link ReadableOrderList#setOrders(List)}
   *   <li>{@link ReadableOrderList#getOrders()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderList.<init>()",
    "List ReadableOrderList.getOrders()",
    "void ReadableOrderList.setOrders(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderList actualReadableOrderList = new ReadableOrderList();
    ArrayList<ReadableOrder> orders = new ArrayList<>();
    actualReadableOrderList.setOrders(orders);
    List<ReadableOrder> actualOrders = actualReadableOrderList.getOrders();

    // Assert
    assertEquals(0, actualReadableOrderList.getNumber());
    assertEquals(0, actualReadableOrderList.getRecordsFiltered());
    assertEquals(0, actualReadableOrderList.getTotalPages());
    assertEquals(0L, actualReadableOrderList.getRecordsTotal());
    assertTrue(actualOrders.isEmpty());
    assertSame(orders, actualOrders);
  }
}
