package com.salesmanager.shop.model.order.history;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOrderStatusHistoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderStatusHistory}
   *   <li>{@link ReadableOrderStatusHistory#setDate(String)}
   *   <li>{@link ReadableOrderStatusHistory#getDate()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderStatusHistory.<init>()",
    "String ReadableOrderStatusHistory.getDate()",
    "void ReadableOrderStatusHistory.setDate(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderStatusHistory actualReadableOrderStatusHistory = new ReadableOrderStatusHistory();
    actualReadableOrderStatusHistory.setDate("2020-03-01");

    // Assert
    assertEquals("2020-03-01", actualReadableOrderStatusHistory.getDate());
    assertNull(actualReadableOrderStatusHistory.getComments());
    assertNull(actualReadableOrderStatusHistory.getOrderStatus());
    assertEquals(0L, actualReadableOrderStatusHistory.getOrderId());
    assertEquals(0L, actualReadableOrderStatusHistory.getId().longValue());
  }
}
