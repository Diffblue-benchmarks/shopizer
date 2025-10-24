package com.salesmanager.shop.model.order.total;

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

public class ReadableTotalDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableTotal}
   *   <li>{@link ReadableTotal#setGrandTotal(String)}
   *   <li>{@link ReadableTotal#setTotals(List)}
   *   <li>{@link ReadableTotal#getGrandTotal()}
   *   <li>{@link ReadableTotal#getTotals()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableTotal.<init>()",
    "String ReadableTotal.getGrandTotal()",
    "List ReadableTotal.getTotals()",
    "void ReadableTotal.setGrandTotal(String)",
    "void ReadableTotal.setTotals(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableTotal actualReadableTotal = new ReadableTotal();
    actualReadableTotal.setGrandTotal("Grand Total");
    ArrayList<ReadableOrderTotal> totals = new ArrayList<>();
    actualReadableTotal.setTotals(totals);
    String actualGrandTotal = actualReadableTotal.getGrandTotal();
    List<ReadableOrderTotal> actualTotals = actualReadableTotal.getTotals();

    // Assert
    assertEquals("Grand Total", actualGrandTotal);
    assertTrue(actualTotals.isEmpty());
    assertSame(totals, actualTotals);
  }
}
