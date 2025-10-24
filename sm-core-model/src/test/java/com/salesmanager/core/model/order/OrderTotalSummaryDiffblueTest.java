package com.salesmanager.core.model.order;

import static org.junit.Assert.assertEquals;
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

public class OrderTotalSummaryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderTotalSummary}
   *   <li>{@link OrderTotalSummary#setSubTotal(BigDecimal)}
   *   <li>{@link OrderTotalSummary#setTaxTotal(BigDecimal)}
   *   <li>{@link OrderTotalSummary#setTotal(BigDecimal)}
   *   <li>{@link OrderTotalSummary#setTotals(List)}
   *   <li>{@link OrderTotalSummary#getSubTotal()}
   *   <li>{@link OrderTotalSummary#getTaxTotal()}
   *   <li>{@link OrderTotalSummary#getTotal()}
   *   <li>{@link OrderTotalSummary#getTotals()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderTotalSummary.<init>()",
    "BigDecimal OrderTotalSummary.getSubTotal()",
    "BigDecimal OrderTotalSummary.getTaxTotal()",
    "BigDecimal OrderTotalSummary.getTotal()",
    "List OrderTotalSummary.getTotals()",
    "void OrderTotalSummary.setSubTotal(BigDecimal)",
    "void OrderTotalSummary.setTaxTotal(BigDecimal)",
    "void OrderTotalSummary.setTotal(BigDecimal)",
    "void OrderTotalSummary.setTotals(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderTotalSummary actualOrderTotalSummary = new OrderTotalSummary();
    BigDecimal subTotal = new BigDecimal("2.3");
    actualOrderTotalSummary.setSubTotal(subTotal);
    BigDecimal taxTotal = new BigDecimal("2.3");
    actualOrderTotalSummary.setTaxTotal(taxTotal);
    BigDecimal total = new BigDecimal("2.3");
    actualOrderTotalSummary.setTotal(total);
    ArrayList<OrderTotal> totals = new ArrayList<>();
    actualOrderTotalSummary.setTotals(totals);
    BigDecimal actualSubTotal = actualOrderTotalSummary.getSubTotal();
    BigDecimal actualTaxTotal = actualOrderTotalSummary.getTaxTotal();
    BigDecimal actualTotal = actualOrderTotalSummary.getTotal();
    List<OrderTotal> actualTotals = actualOrderTotalSummary.getTotals();

    // Assert
    assertTrue(actualTotals.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualSubTotal);
    assertEquals(new BigDecimal("2.3"), actualTaxTotal);
    assertEquals(new BigDecimal("2.3"), actualTotal);
    assertSame(subTotal, actualSubTotal);
    assertSame(taxTotal, actualTaxTotal);
    assertSame(total, actualTotal);
    assertSame(totals, actualTotals);
  }
}
