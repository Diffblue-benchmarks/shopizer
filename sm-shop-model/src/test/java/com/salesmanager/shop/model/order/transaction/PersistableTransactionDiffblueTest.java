package com.salesmanager.shop.model.order.transaction;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableTransactionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableTransaction}
   *   <li>{@link PersistableTransaction#setPaymentType(String)}
   *   <li>{@link PersistableTransaction#setTransactionType(String)}
   *   <li>{@link PersistableTransaction#getPaymentType()}
   *   <li>{@link PersistableTransaction#getTransactionType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableTransaction.<init>()",
    "String PersistableTransaction.getPaymentType()",
    "String PersistableTransaction.getTransactionType()",
    "void PersistableTransaction.setPaymentType(String)",
    "void PersistableTransaction.setTransactionType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableTransaction actualPersistableTransaction = new PersistableTransaction();
    actualPersistableTransaction.setPaymentType("Payment Type");
    actualPersistableTransaction.setTransactionType("Transaction Type");
    String actualPaymentType = actualPersistableTransaction.getPaymentType();

    // Assert
    assertEquals("Payment Type", actualPaymentType);
    assertEquals("Transaction Type", actualPersistableTransaction.getTransactionType());
    assertNull(actualPersistableTransaction.getOrderId());
    assertNull(actualPersistableTransaction.getAmount());
    assertNull(actualPersistableTransaction.getDetails());
    assertNull(actualPersistableTransaction.getTransactionDate());
    assertEquals(0L, actualPersistableTransaction.getId().longValue());
  }
}
