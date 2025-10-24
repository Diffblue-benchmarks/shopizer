package com.salesmanager.core.business.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CreditCardUtilsDiffblueTest {
  /**
   * Test {@link CreditCardUtils#maskCardNumber(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then throw {@link Exception}.
   * </ul>
   *
   * <p>Method under test: {@link CreditCardUtils#maskCardNumber(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CreditCardUtils.maskCardNumber(String)"})
  public void testMaskCardNumber_when42_thenThrowException() throws Exception {
    // Arrange, Act and Assert
    assertThrows(Exception.class, () -> CreditCardUtils.maskCardNumber("42"));
  }

  /**
   * Test {@link CreditCardUtils#maskCardNumber(String)}.
   *
   * <ul>
   *   <li>When {@code Invalid number of digits}.
   *   <li>Then return {@code InvaXXXXXXXXXXgits}.
   * </ul>
   *
   * <p>Method under test: {@link CreditCardUtils#maskCardNumber(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CreditCardUtils.maskCardNumber(String)"})
  public void testMaskCardNumber_whenInvalidNumberOfDigits_thenReturnInvaXXXXXXXXXXgits()
      throws Exception {
    // Arrange, Act and Assert
    assertEquals("InvaXXXXXXXXXXgits", CreditCardUtils.maskCardNumber("Invalid number of digits"));
  }
}
