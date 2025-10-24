package com.salesmanager.shop.model.order.transaction;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.payments.PaymentType;
import com.salesmanager.core.model.payments.TransactionType;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadablePaymentDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadablePayment}
   *   <li>{@link ReadablePayment#setPaymentType(PaymentType)}
   *   <li>{@link ReadablePayment#setTransactionType(TransactionType)}
   *   <li>{@link ReadablePayment#getPaymentType()}
   *   <li>{@link ReadablePayment#getTransactionType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadablePayment.<init>()",
    "PaymentType ReadablePayment.getPaymentType()",
    "TransactionType ReadablePayment.getTransactionType()",
    "void ReadablePayment.setPaymentType(PaymentType)",
    "void ReadablePayment.setTransactionType(TransactionType)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadablePayment actualReadablePayment = new ReadablePayment();
    actualReadablePayment.setPaymentType(PaymentType.CREDITCARD);
    actualReadablePayment.setTransactionType(TransactionType.INIT);
    PaymentType actualPaymentType = actualReadablePayment.getPaymentType();
    TransactionType actualTransactionType = actualReadablePayment.getTransactionType();

    // Assert
    assertNull(actualReadablePayment.getAmount());
    assertNull(actualReadablePayment.getPaymentModule());
    assertEquals(PaymentType.CREDITCARD, actualPaymentType);
    assertEquals(TransactionType.INIT, actualTransactionType);
  }
}
