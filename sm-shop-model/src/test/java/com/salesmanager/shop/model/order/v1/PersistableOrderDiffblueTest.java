package com.salesmanager.shop.model.order.v1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.order.transaction.PersistablePayment;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableOrderDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableOrder}
   *   <li>{@link PersistableOrder#setCustomerId(Long)}
   *   <li>{@link PersistableOrder#setPayment(PersistablePayment)}
   *   <li>{@link PersistableOrder#setShippingQuote(Long)}
   *   <li>{@link PersistableOrder#setShoppingCartId(Long)}
   *   <li>{@link PersistableOrder#getCustomerId()}
   *   <li>{@link PersistableOrder#getPayment()}
   *   <li>{@link PersistableOrder#getShippingQuote()}
   *   <li>{@link PersistableOrder#getShoppingCartId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableOrder.<init>()",
    "Long PersistableOrder.getCustomerId()",
    "PersistablePayment PersistableOrder.getPayment()",
    "Long PersistableOrder.getShippingQuote()",
    "Long PersistableOrder.getShoppingCartId()",
    "void PersistableOrder.setCustomerId(Long)",
    "void PersistableOrder.setPayment(PersistablePayment)",
    "void PersistableOrder.setShippingQuote(Long)",
    "void PersistableOrder.setShoppingCartId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableOrder actualPersistableOrder = new PersistableOrder();
    actualPersistableOrder.setCustomerId(1L);
    PersistablePayment payment = new PersistablePayment();
    payment.setAmount("10");
    payment.setPaymentModule("Payment Module");
    payment.setPaymentToken("ABC123");
    payment.setPaymentType("Payment Type");
    payment.setTransactionType("Transaction Type");
    actualPersistableOrder.setPayment(payment);
    actualPersistableOrder.setShippingQuote(1L);
    actualPersistableOrder.setShoppingCartId(1L);
    Long actualCustomerId = actualPersistableOrder.getCustomerId();
    PersistablePayment actualPayment = actualPersistableOrder.getPayment();
    Long actualShippingQuote = actualPersistableOrder.getShippingQuote();
    Long actualShoppingCartId = actualPersistableOrder.getShoppingCartId();

    // Assert
    assertNull(actualPersistableOrder.getComments());
    assertNull(actualPersistableOrder.getCurrency());
    assertEquals(0L, actualPersistableOrder.getId().longValue());
    assertEquals(1L, actualCustomerId.longValue());
    assertEquals(1L, actualShippingQuote.longValue());
    assertEquals(1L, actualShoppingCartId.longValue());
    assertFalse(actualPersistableOrder.isCustomerAgreement());
    assertTrue(actualPersistableOrder.getAttributes().isEmpty());
    assertSame(payment, actualPayment);
  }
}
