package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ServiceRuntimeExceptionDiffblueTest {
  /**
   * Test {@link ServiceRuntimeException#ServiceRuntimeException(String)}.
   *
   * <p>Method under test: {@link ServiceRuntimeException#ServiceRuntimeException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceRuntimeException.<init>(String)"})
  public void testNewServiceRuntimeException() {
    // Arrange and Act
    ServiceRuntimeException actualServiceRuntimeException =
        new ServiceRuntimeException("An error occurred");

    // Assert
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorMessage());
    assertNull(actualServiceRuntimeException.getErrorCode());
    assertNull(actualServiceRuntimeException.getLocalizedMessage());
    assertNull(actualServiceRuntimeException.getMessage());
    assertNull(actualServiceRuntimeException.getCause());
    assertEquals(0, actualServiceRuntimeException.getSuppressed().length);
  }

  /**
   * Test {@link ServiceRuntimeException#ServiceRuntimeException(String, String)}.
   *
   * <p>Method under test: {@link ServiceRuntimeException#ServiceRuntimeException(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceRuntimeException.<init>(String, String)"})
  public void testNewServiceRuntimeException2() {
    // Arrange and Act
    ServiceRuntimeException actualServiceRuntimeException =
        new ServiceRuntimeException("An error occurred", "An error occurred");

    // Assert
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorMessage());
    assertNull(actualServiceRuntimeException.getLocalizedMessage());
    assertNull(actualServiceRuntimeException.getMessage());
    assertNull(actualServiceRuntimeException.getCause());
    assertEquals(0, actualServiceRuntimeException.getSuppressed().length);
  }

  /**
   * Test {@link ServiceRuntimeException#ServiceRuntimeException(String, Throwable)}.
   *
   * <p>Method under test: {@link ServiceRuntimeException#ServiceRuntimeException(String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceRuntimeException.<init>(String, Throwable)"})
  public void testNewServiceRuntimeException3() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ServiceRuntimeException actualServiceRuntimeException =
        new ServiceRuntimeException("An error occurred", exception);

    // Assert
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getMessage());
    assertNull(actualServiceRuntimeException.getErrorCode());
    assertEquals(0, actualServiceRuntimeException.getSuppressed().length);
    assertSame(exception, actualServiceRuntimeException.getCause());
  }

  /**
   * Test {@link ServiceRuntimeException#ServiceRuntimeException(Throwable)}.
   *
   * <p>Method under test: {@link ServiceRuntimeException#ServiceRuntimeException(Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceRuntimeException.<init>(Throwable)"})
  public void testNewServiceRuntimeException4() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ServiceRuntimeException actualServiceRuntimeException = new ServiceRuntimeException(exception);

    // Assert
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getMessage());
    assertNull(actualServiceRuntimeException.getErrorCode());
    assertNull(actualServiceRuntimeException.getErrorMessage());
    assertEquals(0, actualServiceRuntimeException.getSuppressed().length);
    assertSame(exception, actualServiceRuntimeException.getCause());
  }

  /**
   * Test {@link ServiceRuntimeException#ServiceRuntimeException(String, String, Throwable)}.
   *
   * <ul>
   *   <li>Then return ErrorCode is {@code An error occurred}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRuntimeException#ServiceRuntimeException(String, String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceRuntimeException.<init>(String, String, Throwable)"})
  public void testNewServiceRuntimeException_thenReturnErrorCodeIsAnErrorOccurred() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ServiceRuntimeException actualServiceRuntimeException =
        new ServiceRuntimeException("An error occurred", "An error occurred", exception);

    // Assert
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getMessage());
    assertEquals(0, actualServiceRuntimeException.getSuppressed().length);
    assertSame(exception, actualServiceRuntimeException.getCause());
  }

  /**
   * Test {@link ServiceRuntimeException#ServiceRuntimeException(String, String, Throwable)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then return ErrorCode is {@code 500}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRuntimeException#ServiceRuntimeException(String, String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceRuntimeException.<init>(String, String, Throwable)"})
  public void testNewServiceRuntimeException_whenEmptyString_thenReturnErrorCodeIs500() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ServiceRuntimeException actualServiceRuntimeException =
        new ServiceRuntimeException("", "An error occurred", exception);

    // Assert
    assertEquals("500", actualServiceRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getMessage());
    assertEquals(0, actualServiceRuntimeException.getSuppressed().length);
    assertSame(exception, actualServiceRuntimeException.getCause());
  }

  /**
   * Test {@link ServiceRuntimeException#ServiceRuntimeException(String, String, Throwable)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return ErrorCode is {@code 500}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRuntimeException#ServiceRuntimeException(String, String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceRuntimeException.<init>(String, String, Throwable)"})
  public void testNewServiceRuntimeException_whenNull_thenReturnErrorCodeIs500() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ServiceRuntimeException actualServiceRuntimeException =
        new ServiceRuntimeException(null, "An error occurred", exception);

    // Assert
    assertEquals("500", actualServiceRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getMessage());
    assertEquals(0, actualServiceRuntimeException.getSuppressed().length);
    assertSame(exception, actualServiceRuntimeException.getCause());
  }

  /**
   * Test {@link ServiceRuntimeException#ServiceRuntimeException(String, String, Throwable)}.
   *
   * <ul>
   *   <li>When space.
   *   <li>Then return ErrorCode is {@code 500}.
   * </ul>
   *
   * <p>Method under test: {@link ServiceRuntimeException#ServiceRuntimeException(String, String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceRuntimeException.<init>(String, String, Throwable)"})
  public void testNewServiceRuntimeException_whenSpace_thenReturnErrorCodeIs500() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ServiceRuntimeException actualServiceRuntimeException =
        new ServiceRuntimeException(" ", "An error occurred", exception);

    // Assert
    assertEquals("500", actualServiceRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualServiceRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualServiceRuntimeException.getMessage());
    assertEquals(0, actualServiceRuntimeException.getSuppressed().length);
    assertSame(exception, actualServiceRuntimeException.getCause());
  }
}
