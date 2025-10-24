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

public class ReadableTransactionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableTransaction}
   *   <li>{@link ReadableTransaction#setPaymentType(PaymentType)}
   *   <li>{@link ReadableTransaction#setTransactionType(TransactionType)}
   *   <li>{@link ReadableTransaction#getPaymentType()}
   *   <li>{@link ReadableTransaction#getTransactionType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableTransaction.<init>()",
    "PaymentType ReadableTransaction.getPaymentType()",
    "TransactionType ReadableTransaction.getTransactionType()",
    "void ReadableTransaction.setPaymentType(PaymentType)",
    "void ReadableTransaction.setTransactionType(TransactionType)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableTransaction actualReadableTransaction = new ReadableTransaction();
    actualReadableTransaction.setPaymentType(PaymentType.CREDITCARD);
    actualReadableTransaction.setTransactionType(TransactionType.INIT);
    PaymentType actualPaymentType = actualReadableTransaction.getPaymentType();
    TransactionType actualTransactionType = actualReadableTransaction.getTransactionType();

    // Assert
    assertNull(actualReadableTransaction.getOrderId());
    assertNull(actualReadableTransaction.getAmount());
    assertNull(actualReadableTransaction.getDetails());
    assertNull(actualReadableTransaction.getTransactionDate());
    assertEquals(0L, actualReadableTransaction.getId().longValue());
    assertEquals(PaymentType.CREDITCARD, actualPaymentType);
    assertEquals(TransactionType.INIT, actualTransactionType);
  }
}
