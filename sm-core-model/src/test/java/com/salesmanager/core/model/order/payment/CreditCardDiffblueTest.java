package com.salesmanager.core.model.order.payment;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.payments.CreditCardType;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CreditCardDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CreditCard}
   *   <li>{@link CreditCard#setCardType(CreditCardType)}
   *   <li>{@link CreditCard#setCcCvv(String)}
   *   <li>{@link CreditCard#setCcExpires(String)}
   *   <li>{@link CreditCard#setCcNumber(String)}
   *   <li>{@link CreditCard#setCcOwner(String)}
   *   <li>{@link CreditCard#getCardType()}
   *   <li>{@link CreditCard#getCcCvv()}
   *   <li>{@link CreditCard#getCcExpires()}
   *   <li>{@link CreditCard#getCcNumber()}
   *   <li>{@link CreditCard#getCcOwner()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CreditCard.<init>()",
    "CreditCardType CreditCard.getCardType()",
    "String CreditCard.getCcCvv()",
    "String CreditCard.getCcExpires()",
    "String CreditCard.getCcNumber()",
    "String CreditCard.getCcOwner()",
    "void CreditCard.setCardType(CreditCardType)",
    "void CreditCard.setCcCvv(String)",
    "void CreditCard.setCcExpires(String)",
    "void CreditCard.setCcNumber(String)",
    "void CreditCard.setCcOwner(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CreditCard actualCreditCard = new CreditCard();
    actualCreditCard.setCardType(CreditCardType.AMEX);
    actualCreditCard.setCcCvv("Cc Cvv");
    actualCreditCard.setCcExpires("Cc Expires");
    actualCreditCard.setCcNumber("42");
    actualCreditCard.setCcOwner("Cc Owner");
    CreditCardType actualCardType = actualCreditCard.getCardType();
    String actualCcCvv = actualCreditCard.getCcCvv();
    String actualCcExpires = actualCreditCard.getCcExpires();
    String actualCcNumber = actualCreditCard.getCcNumber();

    // Assert
    assertEquals("42", actualCcNumber);
    assertEquals("Cc Cvv", actualCcCvv);
    assertEquals("Cc Expires", actualCcExpires);
    assertEquals("Cc Owner", actualCreditCard.getCcOwner());
    assertEquals(CreditCardType.AMEX, actualCardType);
  }
}
