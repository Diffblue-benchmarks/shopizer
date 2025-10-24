package com.salesmanager.core.model.payments;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class BasicPaymentDiffblueTest {
  /**
   * Test new {@link BasicPayment} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link BasicPayment}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void BasicPayment.<init>()"})
  public void testNewBasicPayment() {
    // Arrange and Act
    BasicPayment actualBasicPayment = new BasicPayment();

    // Assert
    assertNull(actualBasicPayment.getPaymentType());
    assertNull(actualBasicPayment.getCurrency());
    assertNull(actualBasicPayment.getModuleName());
    assertNull(actualBasicPayment.getAmount());
    assertNull(actualBasicPayment.getPaymentMetaData());
    assertEquals(TransactionType.AUTHORIZECAPTURE, actualBasicPayment.getTransactionType());
  }
}
