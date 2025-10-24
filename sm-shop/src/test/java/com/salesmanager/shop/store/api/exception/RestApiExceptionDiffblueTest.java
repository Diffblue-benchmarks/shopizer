package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class RestApiExceptionDiffblueTest {
  /**
   * Test {@link RestApiException#RestApiException(String)}.
   *
   * <p>Method under test: {@link RestApiException#RestApiException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void RestApiException.<init>(String)"})
  public void testNewRestApiException() {
    // Arrange and Act
    RestApiException actualRestApiException = new RestApiException("An error occurred");

    // Assert
    assertEquals("An error occurred", actualRestApiException.getErrorMessage());
    assertNull(actualRestApiException.getErrorCode());
    assertNull(actualRestApiException.getLocalizedMessage());
    assertNull(actualRestApiException.getMessage());
    assertNull(actualRestApiException.getCause());
    assertEquals(0, actualRestApiException.getSuppressed().length);
  }

  /**
   * Test {@link RestApiException#RestApiException(String, String)}.
   *
   * <p>Method under test: {@link RestApiException#RestApiException(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void RestApiException.<init>(String, String)"})
  public void testNewRestApiException2() {
    // Arrange and Act
    RestApiException actualRestApiException =
        new RestApiException("An error occurred", "An error occurred");

    // Assert
    assertEquals("An error occurred", actualRestApiException.getErrorCode());
    assertEquals("An error occurred", actualRestApiException.getErrorMessage());
    assertNull(actualRestApiException.getLocalizedMessage());
    assertNull(actualRestApiException.getMessage());
    assertNull(actualRestApiException.getCause());
    assertEquals(0, actualRestApiException.getSuppressed().length);
  }

  /**
   * Test {@link RestApiException#RestApiException(String, String, Throwable)}.
   *
   * <p>Method under test: {@link RestApiException#RestApiException(String, String, Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void RestApiException.<init>(String, String, Throwable)"})
  public void testNewRestApiException3() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    RestApiException actualRestApiException =
        new RestApiException("An error occurred", "An error occurred", exception);

    // Assert
    assertEquals("An error occurred", actualRestApiException.getErrorCode());
    assertEquals("An error occurred", actualRestApiException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualRestApiException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualRestApiException.getMessage());
    assertEquals(0, actualRestApiException.getSuppressed().length);
    assertSame(exception, actualRestApiException.getCause());
  }

  /**
   * Test {@link RestApiException#RestApiException(String, Throwable)}.
   *
   * <p>Method under test: {@link RestApiException#RestApiException(String, Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void RestApiException.<init>(String, Throwable)"})
  public void testNewRestApiException4() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    RestApiException actualRestApiException = new RestApiException("An error occurred", exception);

    // Assert
    assertEquals("An error occurred", actualRestApiException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualRestApiException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualRestApiException.getMessage());
    assertNull(actualRestApiException.getErrorCode());
    assertEquals(0, actualRestApiException.getSuppressed().length);
    assertSame(exception, actualRestApiException.getCause());
  }

  /**
   * Test {@link RestApiException#RestApiException(Throwable)}.
   *
   * <p>Method under test: {@link RestApiException#RestApiException(Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void RestApiException.<init>(Throwable)"})
  public void testNewRestApiException5() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    RestApiException actualRestApiException = new RestApiException(exception);

    // Assert
    assertEquals("java.lang.Throwable", actualRestApiException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualRestApiException.getMessage());
    assertNull(actualRestApiException.getErrorCode());
    assertNull(actualRestApiException.getErrorMessage());
    assertEquals(0, actualRestApiException.getSuppressed().length);
    assertSame(exception, actualRestApiException.getCause());
  }
}
