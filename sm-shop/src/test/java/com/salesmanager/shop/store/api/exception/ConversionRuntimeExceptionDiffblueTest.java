package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ConversionRuntimeExceptionDiffblueTest {
  /**
   * Test {@link ConversionRuntimeException#ConversionRuntimeException(String)}.
   *
   * <p>Method under test: {@link ConversionRuntimeException#ConversionRuntimeException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ConversionRuntimeException.<init>(String)"})
  public void testNewConversionRuntimeException() {
    // Arrange and Act
    ConversionRuntimeException actualConversionRuntimeException =
        new ConversionRuntimeException("An error occurred");

    // Assert
    assertEquals("An error occurred", actualConversionRuntimeException.getErrorMessage());
    assertNull(actualConversionRuntimeException.getErrorCode());
    assertNull(actualConversionRuntimeException.getLocalizedMessage());
    assertNull(actualConversionRuntimeException.getMessage());
    assertNull(actualConversionRuntimeException.getCause());
    assertEquals(0, actualConversionRuntimeException.getSuppressed().length);
  }

  /**
   * Test {@link ConversionRuntimeException#ConversionRuntimeException(String, String)}.
   *
   * <p>Method under test: {@link ConversionRuntimeException#ConversionRuntimeException(String,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ConversionRuntimeException.<init>(String, String)"})
  public void testNewConversionRuntimeException2() {
    // Arrange and Act
    ConversionRuntimeException actualConversionRuntimeException =
        new ConversionRuntimeException("An error occurred", "An error occurred");

    // Assert
    assertEquals("An error occurred", actualConversionRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualConversionRuntimeException.getErrorMessage());
    assertNull(actualConversionRuntimeException.getLocalizedMessage());
    assertNull(actualConversionRuntimeException.getMessage());
    assertNull(actualConversionRuntimeException.getCause());
    assertEquals(0, actualConversionRuntimeException.getSuppressed().length);
  }

  /**
   * Test {@link ConversionRuntimeException#ConversionRuntimeException(String, String, Throwable)}.
   *
   * <p>Method under test: {@link ConversionRuntimeException#ConversionRuntimeException(String,
   * String, Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ConversionRuntimeException.<init>(String, String, Throwable)"})
  public void testNewConversionRuntimeException3() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ConversionRuntimeException actualConversionRuntimeException =
        new ConversionRuntimeException("An error occurred", "An error occurred", exception);

    // Assert
    assertEquals("An error occurred", actualConversionRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualConversionRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualConversionRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualConversionRuntimeException.getMessage());
    assertEquals(0, actualConversionRuntimeException.getSuppressed().length);
    assertSame(exception, actualConversionRuntimeException.getCause());
  }

  /**
   * Test {@link ConversionRuntimeException#ConversionRuntimeException(String, Throwable)}.
   *
   * <p>Method under test: {@link ConversionRuntimeException#ConversionRuntimeException(String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ConversionRuntimeException.<init>(String, Throwable)"})
  public void testNewConversionRuntimeException4() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ConversionRuntimeException actualConversionRuntimeException =
        new ConversionRuntimeException("An error occurred", exception);

    // Assert
    assertEquals("An error occurred", actualConversionRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualConversionRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualConversionRuntimeException.getMessage());
    assertNull(actualConversionRuntimeException.getErrorCode());
    assertEquals(0, actualConversionRuntimeException.getSuppressed().length);
    assertSame(exception, actualConversionRuntimeException.getCause());
  }

  /**
   * Test {@link ConversionRuntimeException#ConversionRuntimeException(Throwable)}.
   *
   * <p>Method under test: {@link ConversionRuntimeException#ConversionRuntimeException(Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ConversionRuntimeException.<init>(Throwable)"})
  public void testNewConversionRuntimeException5() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ConversionRuntimeException actualConversionRuntimeException =
        new ConversionRuntimeException(exception);

    // Assert
    assertEquals("java.lang.Throwable", actualConversionRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualConversionRuntimeException.getMessage());
    assertNull(actualConversionRuntimeException.getErrorCode());
    assertNull(actualConversionRuntimeException.getErrorMessage());
    assertEquals(0, actualConversionRuntimeException.getSuppressed().length);
    assertSame(exception, actualConversionRuntimeException.getCause());
  }
}
