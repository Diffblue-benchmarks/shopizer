package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.order.total.ReadableOrderTotal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOrderTotalSummaryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderTotalSummary}
   *   <li>{@link ReadableOrderTotalSummary#setSubTotal(String)}
   *   <li>{@link ReadableOrderTotalSummary#setTaxTotal(String)}
   *   <li>{@link ReadableOrderTotalSummary#setTotal(String)}
   *   <li>{@link ReadableOrderTotalSummary#setTotals(List)}
   *   <li>{@link ReadableOrderTotalSummary#getSubTotal()}
   *   <li>{@link ReadableOrderTotalSummary#getTaxTotal()}
   *   <li>{@link ReadableOrderTotalSummary#getTotal()}
   *   <li>{@link ReadableOrderTotalSummary#getTotals()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderTotalSummary.<init>()",
    "String ReadableOrderTotalSummary.getSubTotal()",
    "String ReadableOrderTotalSummary.getTaxTotal()",
    "String ReadableOrderTotalSummary.getTotal()",
    "List ReadableOrderTotalSummary.getTotals()",
    "void ReadableOrderTotalSummary.setSubTotal(String)",
    "void ReadableOrderTotalSummary.setTaxTotal(String)",
    "void ReadableOrderTotalSummary.setTotal(String)",
    "void ReadableOrderTotalSummary.setTotals(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderTotalSummary actualReadableOrderTotalSummary = new ReadableOrderTotalSummary();
    actualReadableOrderTotalSummary.setSubTotal("Sub Total");
    actualReadableOrderTotalSummary.setTaxTotal("Tax Total");
    actualReadableOrderTotalSummary.setTotal("Total");
    ArrayList<ReadableOrderTotal> totals = new ArrayList<>();
    actualReadableOrderTotalSummary.setTotals(totals);
    String actualSubTotal = actualReadableOrderTotalSummary.getSubTotal();
    String actualTaxTotal = actualReadableOrderTotalSummary.getTaxTotal();
    String actualTotal = actualReadableOrderTotalSummary.getTotal();
    List<ReadableOrderTotal> actualTotals = actualReadableOrderTotalSummary.getTotals();

    // Assert
    assertEquals("Sub Total", actualSubTotal);
    assertEquals("Tax Total", actualTaxTotal);
    assertEquals("Total", actualTotal);
    assertTrue(actualTotals.isEmpty());
    assertSame(totals, actualTotals);
  }
}
