package com.salesmanager.shop.model.order.transaction;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PaymentEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PaymentEntity}
   *   <li>{@link PaymentEntity#setAmount(String)}
   *   <li>{@link PaymentEntity#setPaymentModule(String)}
   *   <li>{@link PaymentEntity#getAmount()}
   *   <li>{@link PaymentEntity#getPaymentModule()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PaymentEntity.<init>()",
    "String PaymentEntity.getAmount()",
    "String PaymentEntity.getPaymentModule()",
    "void PaymentEntity.setAmount(String)",
    "void PaymentEntity.setPaymentModule(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PaymentEntity actualPaymentEntity = new PaymentEntity();
    actualPaymentEntity.setAmount("10");
    actualPaymentEntity.setPaymentModule("Payment Module");
    String actualAmount = actualPaymentEntity.getAmount();

    // Assert
    assertEquals("10", actualAmount);
    assertEquals("Payment Module", actualPaymentEntity.getPaymentModule());
  }
}
