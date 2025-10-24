package com.salesmanager.core.model.payments;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PaypalPaymentDiffblueTest {
  /**
   * Test new {@link PaypalPayment} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PaypalPayment}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaypalPayment.<init>()"})
  public void testNewPaypalPayment() {
    // Arrange and Act
    PaypalPayment actualPaypalPayment = new PaypalPayment();

    // Assert
    assertNull(actualPaypalPayment.getCurrency());
    assertNull(actualPaypalPayment.getModuleName());
    assertNull(actualPaypalPayment.getPayerId());
    assertNull(actualPaypalPayment.getPaymentToken());
    assertNull(actualPaypalPayment.getAmount());
    assertNull(actualPaypalPayment.getPaymentMetaData());
    assertEquals(PaymentType.PAYPAL, actualPaypalPayment.getPaymentType());
    assertEquals(TransactionType.AUTHORIZECAPTURE, actualPaypalPayment.getTransactionType());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link PaypalPayment#setPayerId(String)}
   *   <li>{@link PaypalPayment#setPaymentToken(String)}
   *   <li>{@link PaypalPayment#getPayerId()}
   *   <li>{@link PaypalPayment#getPaymentToken()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String PaypalPayment.getPayerId()",
    "String PaypalPayment.getPaymentToken()",
    "void PaypalPayment.setPayerId(String)",
    "void PaypalPayment.setPaymentToken(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    PaypalPayment paypalPayment = new PaypalPayment();

    // Act
    paypalPayment.setPayerId("42");
    paypalPayment.setPaymentToken("ABC123");
    String actualPayerId = paypalPayment.getPayerId();

    // Assert
    assertEquals("42", actualPayerId);
    assertEquals("ABC123", paypalPayment.getPaymentToken());
  }
}
