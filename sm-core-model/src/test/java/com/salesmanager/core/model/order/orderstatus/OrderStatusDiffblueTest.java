package com.salesmanager.core.model.order.orderstatus;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderStatusDiffblueTest {
  /**
   * Test {@link OrderStatus#getValue()}.
   *
   * <p>Method under test: {@link OrderStatus#getValue()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.lang.String OrderStatus.getValue()"})
  public void testGetValue() {
    // Arrange, Act and Assert
    assertEquals("ordered", OrderStatus.valueOf("ORDERED").getValue());
  }
}
