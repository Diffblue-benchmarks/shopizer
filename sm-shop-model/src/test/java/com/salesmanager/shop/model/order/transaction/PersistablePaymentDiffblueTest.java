package com.salesmanager.shop.model.order.transaction;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistablePaymentDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistablePayment}
   *   <li>{@link PersistablePayment#setPaymentToken(String)}
   *   <li>{@link PersistablePayment#setPaymentType(String)}
   *   <li>{@link PersistablePayment#setTransactionType(String)}
   *   <li>{@link PersistablePayment#getPaymentToken()}
   *   <li>{@link PersistablePayment#getPaymentType()}
   *   <li>{@link PersistablePayment#getTransactionType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistablePayment.<init>()",
    "String PersistablePayment.getPaymentToken()",
    "String PersistablePayment.getPaymentType()",
    "String PersistablePayment.getTransactionType()",
    "void PersistablePayment.setPaymentToken(String)",
    "void PersistablePayment.setPaymentType(String)",
    "void PersistablePayment.setTransactionType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistablePayment actualPersistablePayment = new PersistablePayment();
    actualPersistablePayment.setPaymentToken("ABC123");
    actualPersistablePayment.setPaymentType("Payment Type");
    actualPersistablePayment.setTransactionType("Transaction Type");
    String actualPaymentToken = actualPersistablePayment.getPaymentToken();
    String actualPaymentType = actualPersistablePayment.getPaymentType();

    // Assert
    assertEquals("ABC123", actualPaymentToken);
    assertEquals("Payment Type", actualPaymentType);
    assertEquals("Transaction Type", actualPersistablePayment.getTransactionType());
    assertNull(actualPersistablePayment.getAmount());
    assertNull(actualPersistablePayment.getPaymentModule());
  }
}
