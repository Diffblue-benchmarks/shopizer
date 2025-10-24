package com.salesmanager.core.model.payments;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.reference.currency.Currency;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PaymentDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Payment#setAmount(BigDecimal)}
   *   <li>{@link Payment#setCurrency(Currency)}
   *   <li>{@link Payment#setModuleName(String)}
   *   <li>{@link Payment#setPaymentMetaData(Map)}
   *   <li>{@link Payment#setPaymentType(PaymentType)}
   *   <li>{@link Payment#setTransactionType(TransactionType)}
   *   <li>{@link Payment#getAmount()}
   *   <li>{@link Payment#getCurrency()}
   *   <li>{@link Payment#getModuleName()}
   *   <li>{@link Payment#getPaymentMetaData()}
   *   <li>{@link Payment#getPaymentType()}
   *   <li>{@link Payment#getTransactionType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "BigDecimal Payment.getAmount()",
    "Currency Payment.getCurrency()",
    "String Payment.getModuleName()",
    "Map Payment.getPaymentMetaData()",
    "PaymentType Payment.getPaymentType()",
    "TransactionType Payment.getTransactionType()",
    "void Payment.setAmount(BigDecimal)",
    "void Payment.setCurrency(Currency)",
    "void Payment.setModuleName(String)",
    "void Payment.setPaymentMetaData(Map)",
    "void Payment.setPaymentType(PaymentType)",
    "void Payment.setTransactionType(TransactionType)"
  })
  public void testGettersAndSetters() {
    // Arrange
    Payment payment = new Payment();
    BigDecimal amount = new BigDecimal("2.3");

    // Act
    payment.setAmount(amount);
    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    payment.setCurrency(currency);
    payment.setModuleName("Module Name");
    HashMap<String, String> paymentMetaData = new HashMap<>();
    payment.setPaymentMetaData(paymentMetaData);
    payment.setPaymentType(PaymentType.CREDITCARD);
    payment.setTransactionType(TransactionType.INIT);
    BigDecimal actualAmount = payment.getAmount();
    Currency actualCurrency = payment.getCurrency();
    String actualModuleName = payment.getModuleName();
    Map<String, String> actualPaymentMetaData = payment.getPaymentMetaData();
    PaymentType actualPaymentType = payment.getPaymentType();

    // Assert
    assertEquals("Module Name", actualModuleName);
    assertEquals(PaymentType.CREDITCARD, actualPaymentType);
    assertEquals(TransactionType.INIT, payment.getTransactionType());
    assertTrue(actualPaymentMetaData.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualAmount);
    assertSame(currency, actualCurrency);
    assertSame(amount, actualAmount);
    assertSame(paymentMetaData, actualPaymentMetaData);
  }

  /**
   * Test new {@link Payment} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link Payment}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Payment.<init>()"})
  public void testNewPayment() {
    // Arrange and Act
    Payment actualPayment = new Payment();

    // Assert
    assertNull(actualPayment.getPaymentType());
    assertNull(actualPayment.getCurrency());
    assertNull(actualPayment.getModuleName());
    assertNull(actualPayment.getAmount());
    assertNull(actualPayment.getPaymentMetaData());
    assertEquals(TransactionType.AUTHORIZECAPTURE, actualPayment.getTransactionType());
  }
}
