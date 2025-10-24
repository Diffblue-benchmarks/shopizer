package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SanitizeUtilsDiffblueTest {
  /**
   * Test {@link SanitizeUtils#getSafeString(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link SanitizeUtils#getSafeString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String SanitizeUtils.getSafeString(String)"})
  public void testGetSafeString_when42_thenReturn42() {
    // Arrange, Act and Assert
    assertEquals("42", SanitizeUtils.getSafeString("42"));
  }

  /**
   * Test {@link SanitizeUtils#getSafeString(String)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then return empty string.
   * </ul>
   *
   * <p>Method under test: {@link SanitizeUtils#getSafeString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String SanitizeUtils.getSafeString(String)"})
  public void testGetSafeString_whenEmptyString_thenReturnEmptyString() {
    // Arrange, Act and Assert
    assertEquals("", SanitizeUtils.getSafeString(""));
  }

  /**
   * Test {@link SanitizeUtils#getSafeString(String)}.
   *
   * <ul>
   *   <li>When null.
   *   <li>Then return empty string.
   * </ul>
   *
   * <p>Method under test: {@link SanitizeUtils#getSafeString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String SanitizeUtils.getSafeString(String)"})
  public void testGetSafeString_whenNull_thenReturnEmptyString() {
    // Arrange, Act and Assert
    assertEquals("", SanitizeUtils.getSafeString("\u0000"));
  }

  /**
   * Test {@link SanitizeUtils#getSafeRequestParamString(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link SanitizeUtils#getSafeRequestParamString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String SanitizeUtils.getSafeRequestParamString(String)"})
  public void testGetSafeRequestParamString_when42_thenReturn42() {
    // Arrange, Act and Assert
    assertEquals("42", SanitizeUtils.getSafeRequestParamString("42"));
  }

  /**
   * Test {@link SanitizeUtils#getSafeRequestParamString(String)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then return empty string.
   * </ul>
   *
   * <p>Method under test: {@link SanitizeUtils#getSafeRequestParamString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String SanitizeUtils.getSafeRequestParamString(String)"})
  public void testGetSafeRequestParamString_whenEmptyString_thenReturnEmptyString() {
    // Arrange, Act and Assert
    assertEquals("", SanitizeUtils.getSafeRequestParamString(""));
  }

  /**
   * Test {@link SanitizeUtils#getSafeRequestParamString(String)}.
   *
   * <ul>
   *   <li>When {@code Value}.
   *   <li>Then return {@code Value}.
   * </ul>
   *
   * <p>Method under test: {@link SanitizeUtils#getSafeRequestParamString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String SanitizeUtils.getSafeRequestParamString(String)"})
  public void testGetSafeRequestParamString_whenValue_thenReturnValue() {
    // Arrange, Act and Assert
    assertEquals("Value", SanitizeUtils.getSafeRequestParamString("Value"));
  }
}
