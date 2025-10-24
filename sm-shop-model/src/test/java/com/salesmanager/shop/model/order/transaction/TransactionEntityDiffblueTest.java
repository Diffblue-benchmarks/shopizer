package com.salesmanager.shop.model.order.transaction;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class TransactionEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link TransactionEntity}
   *   <li>{@link TransactionEntity#setAmount(String)}
   *   <li>{@link TransactionEntity#setDetails(String)}
   *   <li>{@link TransactionEntity#setOrderId(Long)}
   *   <li>{@link TransactionEntity#setTransactionDate(String)}
   *   <li>{@link TransactionEntity#getAmount()}
   *   <li>{@link TransactionEntity#getDetails()}
   *   <li>{@link TransactionEntity#getOrderId()}
   *   <li>{@link TransactionEntity#getTransactionDate()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void TransactionEntity.<init>()",
    "String TransactionEntity.getAmount()",
    "String TransactionEntity.getDetails()",
    "Long TransactionEntity.getOrderId()",
    "String TransactionEntity.getTransactionDate()",
    "void TransactionEntity.setAmount(String)",
    "void TransactionEntity.setDetails(String)",
    "void TransactionEntity.setOrderId(Long)",
    "void TransactionEntity.setTransactionDate(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    TransactionEntity actualTransactionEntity = new TransactionEntity();
    actualTransactionEntity.setAmount("10");
    actualTransactionEntity.setDetails("Details");
    actualTransactionEntity.setOrderId(1L);
    actualTransactionEntity.setTransactionDate("2020-03-01");
    String actualAmount = actualTransactionEntity.getAmount();
    String actualDetails = actualTransactionEntity.getDetails();
    Long actualOrderId = actualTransactionEntity.getOrderId();

    // Assert
    assertEquals("10", actualAmount);
    assertEquals("2020-03-01", actualTransactionEntity.getTransactionDate());
    assertEquals("Details", actualDetails);
    assertEquals(0L, actualTransactionEntity.getId().longValue());
    assertEquals(1L, actualOrderId.longValue());
  }
}
