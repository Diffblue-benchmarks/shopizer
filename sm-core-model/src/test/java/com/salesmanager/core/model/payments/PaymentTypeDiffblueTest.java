package com.salesmanager.core.model.payments;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PaymentTypeDiffblueTest {
  /**
   * Test {@link PaymentType#fromString(String)}.
   *
   * <ul>
   *   <li>When {@code ACCOUNTCREDIT}.
   *   <li>Then return {@code ACCOUNTCREDIT}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentType#fromString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaymentType PaymentType.fromString(String)"})
  public void testFromString_whenAccountcredit_thenReturnAccountcredit() {
    // Arrange, Act and Assert
    assertEquals(PaymentType.ACCOUNTCREDIT, PaymentType.fromString("ACCOUNTCREDIT"));
  }

  /**
   * Test {@link PaymentType#fromString(String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentType#fromString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaymentType PaymentType.fromString(String)"})
  public void testFromString_whenNull_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(PaymentType.fromString(null));
  }

  /**
   * Test {@link PaymentType#fromString(String)}.
   *
   * <ul>
   *   <li>When {@code Text}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentType#fromString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaymentType PaymentType.fromString(String)"})
  public void testFromString_whenText_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(PaymentType.fromString("Text"));
  }
}
