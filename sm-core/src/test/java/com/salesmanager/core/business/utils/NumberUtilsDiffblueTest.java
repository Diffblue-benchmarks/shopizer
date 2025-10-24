package com.salesmanager.core.business.utils;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class NumberUtilsDiffblueTest {
  /**
   * Test {@link NumberUtils#isPositive(Long)}.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link NumberUtils#isPositive(Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean NumberUtils.isPositive(Long)"})
  public void testIsPositive_whenOne_thenReturnTrue() {
    // Arrange, Act and Assert
    assertTrue(NumberUtils.isPositive(1L));
  }

  /**
   * Test {@link NumberUtils#isPositive(Long)}.
   *
   * <ul>
   *   <li>When zero.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link NumberUtils#isPositive(Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean NumberUtils.isPositive(Long)"})
  public void testIsPositive_whenZero_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(NumberUtils.isPositive(0L));
  }
}
