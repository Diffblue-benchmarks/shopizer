package com.salesmanager.core.business.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ConversionExceptionDiffblueTest {
  /**
   * Test {@link ConversionException#ConversionException(String)}.
   *
   * <ul>
   *   <li>When {@code Msg}.
   *   <li>Then return Cause is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ConversionException#ConversionException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ConversionException.<init>(String)",
    "void ConversionException.<init>(String, Throwable)",
    "void ConversionException.<init>(Throwable)"
  })
  public void testNewConversionException_whenMsg_thenReturnCauseIsNull() {
    // Arrange and Act
    ConversionException actualConversionException = new ConversionException("Msg");

    // Assert
    assertEquals("Msg", actualConversionException.getMessage());
    assertNull(actualConversionException.getCause());
    assertEquals(0, actualConversionException.getSuppressed().length);
  }

  /**
   * Test {@link ConversionException#ConversionException(String, Throwable)}.
   *
   * <ul>
   *   <li>When {@code Msg}.
   *   <li>Then return Message is {@code Msg}.
   * </ul>
   *
   * <p>Method under test: {@link ConversionException#ConversionException(String, Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ConversionException.<init>(String)",
    "void ConversionException.<init>(String, Throwable)",
    "void ConversionException.<init>(Throwable)"
  })
  public void testNewConversionException_whenMsg_thenReturnMessageIsMsg() {
    // Arrange
    Throwable cause = new Throwable();

    // Act
    ConversionException actualConversionException = new ConversionException("Msg", cause);

    // Assert
    assertEquals("Msg", actualConversionException.getMessage());
    assertEquals(0, actualConversionException.getSuppressed().length);
    assertSame(cause, actualConversionException.getCause());
  }

  /**
   * Test {@link ConversionException#ConversionException(Throwable)}.
   *
   * <ul>
   *   <li>When {@link Throwable#Throwable()}.
   *   <li>Then return Message is {@code Throwable}.
   * </ul>
   *
   * <p>Method under test: {@link ConversionException#ConversionException(Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ConversionException.<init>(String)",
    "void ConversionException.<init>(String, Throwable)",
    "void ConversionException.<init>(Throwable)"
  })
  public void testNewConversionException_whenThrowable_thenReturnMessageIsJavaLangThrowable() {
    // Arrange
    Throwable t = new Throwable();

    // Act
    ConversionException actualConversionException = new ConversionException(t);

    // Assert
    assertEquals("java.lang.Throwable", actualConversionException.getMessage());
    assertEquals(0, actualConversionException.getSuppressed().length);
    assertSame(t, actualConversionException.getCause());
  }
}
