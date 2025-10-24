package com.salesmanager.shop.model.order.v1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.order.OrderAttribute;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Order}
   *   <li>{@link Order#setAttributes(List)}
   *   <li>{@link Order#setComments(String)}
   *   <li>{@link Order#setCurrency(String)}
   *   <li>{@link Order#setCustomerAgreement(boolean)}
   *   <li>{@link Order#getAttributes()}
   *   <li>{@link Order#getComments()}
   *   <li>{@link Order#getCurrency()}
   *   <li>{@link Order#isCustomerAgreement()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Order.<init>()",
    "List Order.getAttributes()",
    "String Order.getComments()",
    "String Order.getCurrency()",
    "boolean Order.isCustomerAgreement()",
    "void Order.setAttributes(List)",
    "void Order.setComments(String)",
    "void Order.setCurrency(String)",
    "void Order.setCustomerAgreement(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Order actualOrder = new Order();
    ArrayList<OrderAttribute> attributes = new ArrayList<>();
    actualOrder.setAttributes(attributes);
    actualOrder.setComments("Comments");
    actualOrder.setCurrency("GBP");
    actualOrder.setCustomerAgreement(true);
    List<OrderAttribute> actualAttributes = actualOrder.getAttributes();
    String actualComments = actualOrder.getComments();
    String actualCurrency = actualOrder.getCurrency();
    boolean actualIsCustomerAgreementResult = actualOrder.isCustomerAgreement();

    // Assert
    assertEquals("Comments", actualComments);
    assertEquals("GBP", actualCurrency);
    assertEquals(0L, actualOrder.getId().longValue());
    assertTrue(actualIsCustomerAgreementResult);
    assertTrue(actualAttributes.isEmpty());
    assertSame(attributes, actualAttributes);
  }
}
