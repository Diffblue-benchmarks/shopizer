package com.salesmanager.core.model.payments;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CreditCardPaymentDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link CreditCardPayment#setCardOwner(String)}
   *   <li>{@link CreditCardPayment#setCredidCardValidationNumber(String)}
   *   <li>{@link CreditCardPayment#setCreditCard(CreditCardType)}
   *   <li>{@link CreditCardPayment#setCreditCardNumber(String)}
   *   <li>{@link CreditCardPayment#setExpirationMonth(String)}
   *   <li>{@link CreditCardPayment#setExpirationYear(String)}
   *   <li>{@link CreditCardPayment#getCardOwner()}
   *   <li>{@link CreditCardPayment#getCredidCardValidationNumber()}
   *   <li>{@link CreditCardPayment#getCreditCard()}
   *   <li>{@link CreditCardPayment#getCreditCardNumber()}
   *   <li>{@link CreditCardPayment#getExpirationMonth()}
   *   <li>{@link CreditCardPayment#getExpirationYear()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String CreditCardPayment.getCardOwner()",
    "String CreditCardPayment.getCredidCardValidationNumber()",
    "CreditCardType CreditCardPayment.getCreditCard()",
    "String CreditCardPayment.getCreditCardNumber()",
    "String CreditCardPayment.getExpirationMonth()",
    "String CreditCardPayment.getExpirationYear()",
    "void CreditCardPayment.setCardOwner(String)",
    "void CreditCardPayment.setCredidCardValidationNumber(String)",
    "void CreditCardPayment.setCreditCard(CreditCardType)",
    "void CreditCardPayment.setCreditCardNumber(String)",
    "void CreditCardPayment.setExpirationMonth(String)",
    "void CreditCardPayment.setExpirationYear(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    CreditCardPayment creditCardPayment = new CreditCardPayment();

    // Act
    creditCardPayment.setCardOwner("Card Owner");
    creditCardPayment.setCredidCardValidationNumber("42");
    creditCardPayment.setCreditCard(CreditCardType.AMEX);
    creditCardPayment.setCreditCardNumber("42");
    creditCardPayment.setExpirationMonth("Expiration Month");
    creditCardPayment.setExpirationYear("Expiration Year");
    String actualCardOwner = creditCardPayment.getCardOwner();
    String actualCredidCardValidationNumber = creditCardPayment.getCredidCardValidationNumber();
    CreditCardType actualCreditCard = creditCardPayment.getCreditCard();
    String actualCreditCardNumber = creditCardPayment.getCreditCardNumber();
    String actualExpirationMonth = creditCardPayment.getExpirationMonth();

    // Assert
    assertEquals("42", actualCredidCardValidationNumber);
    assertEquals("42", actualCreditCardNumber);
    assertEquals("Card Owner", actualCardOwner);
    assertEquals("Expiration Month", actualExpirationMonth);
    assertEquals("Expiration Year", creditCardPayment.getExpirationYear());
    assertEquals(CreditCardType.AMEX, actualCreditCard);
  }

  /**
   * Test new {@link CreditCardPayment} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link CreditCardPayment}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CreditCardPayment.<init>()"})
  public void testNewCreditCardPayment() {
    // Arrange and Act
    CreditCardPayment actualCreditCardPayment = new CreditCardPayment();

    // Assert
    assertNull(actualCreditCardPayment.getCreditCard());
    assertNull(actualCreditCardPayment.getPaymentType());
    assertNull(actualCreditCardPayment.getCurrency());
    assertNull(actualCreditCardPayment.getCardOwner());
    assertNull(actualCreditCardPayment.getCredidCardValidationNumber());
    assertNull(actualCreditCardPayment.getCreditCardNumber());
    assertNull(actualCreditCardPayment.getExpirationMonth());
    assertNull(actualCreditCardPayment.getExpirationYear());
    assertNull(actualCreditCardPayment.getModuleName());
    assertNull(actualCreditCardPayment.getAmount());
    assertNull(actualCreditCardPayment.getPaymentMetaData());
    assertEquals(TransactionType.AUTHORIZECAPTURE, actualCreditCardPayment.getTransactionType());
  }
}
