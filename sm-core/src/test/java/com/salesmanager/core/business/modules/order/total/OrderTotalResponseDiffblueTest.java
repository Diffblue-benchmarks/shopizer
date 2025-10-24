package com.salesmanager.core.business.modules.order.total;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderTotalResponseDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderTotalResponse}
   *   <li>{@link OrderTotalResponse#setDiscount(Double)}
   *   <li>{@link OrderTotalResponse#setExpiration(String)}
   *   <li>{@link OrderTotalResponse#getDiscount()}
   *   <li>{@link OrderTotalResponse#getExpiration()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderTotalResponse.<init>()",
    "Double OrderTotalResponse.getDiscount()",
    "String OrderTotalResponse.getExpiration()",
    "void OrderTotalResponse.setDiscount(Double)",
    "void OrderTotalResponse.setExpiration(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderTotalResponse actualOrderTotalResponse = new OrderTotalResponse();
    actualOrderTotalResponse.setDiscount(10.0d);
    actualOrderTotalResponse.setExpiration("Expiration");
    Double actualDiscount = actualOrderTotalResponse.getDiscount();

    // Assert
    assertEquals("Expiration", actualOrderTotalResponse.getExpiration());
    assertEquals(10.0d, actualDiscount.doubleValue(), 0.0);
  }
}
