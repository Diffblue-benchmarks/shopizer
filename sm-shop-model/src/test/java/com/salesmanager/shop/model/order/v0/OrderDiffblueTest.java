package com.salesmanager.shop.model.order.v0;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderDiffblueTest {
  /**
   * Test new {@link Order} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link Order}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Order.<init>()"})
  public void testNewOrder() {
    // Arrange, Act and Assert
    assertEquals(0L, new Order().getId().longValue());
  }
}
