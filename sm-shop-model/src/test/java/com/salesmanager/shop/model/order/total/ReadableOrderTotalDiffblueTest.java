package com.salesmanager.shop.model.order.total;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOrderTotalDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderTotal}
   *   <li>{@link ReadableOrderTotal#setDiscounted(boolean)}
   *   <li>{@link ReadableOrderTotal#setTotal(String)}
   *   <li>{@link ReadableOrderTotal#getTotal()}
   *   <li>{@link ReadableOrderTotal#isDiscounted()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderTotal.<init>()",
    "String ReadableOrderTotal.getTotal()",
    "boolean ReadableOrderTotal.isDiscounted()",
    "void ReadableOrderTotal.setDiscounted(boolean)",
    "void ReadableOrderTotal.setTotal(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderTotal actualReadableOrderTotal = new ReadableOrderTotal();
    actualReadableOrderTotal.setDiscounted(true);
    actualReadableOrderTotal.setTotal("Total");
    String actualTotal = actualReadableOrderTotal.getTotal();
    boolean actualIsDiscountedResult = actualReadableOrderTotal.isDiscounted();

    // Assert
    assertEquals("Total", actualTotal);
    assertNull(actualReadableOrderTotal.getCode());
    assertNull(actualReadableOrderTotal.getModule());
    assertNull(actualReadableOrderTotal.getText());
    assertNull(actualReadableOrderTotal.getTitle());
    assertNull(actualReadableOrderTotal.getValue());
    assertEquals(0, actualReadableOrderTotal.getOrder());
    assertEquals(0L, actualReadableOrderTotal.getId().longValue());
    assertTrue(actualIsDiscountedResult);
  }
}
