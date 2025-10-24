package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class GenericRuntimeExceptionDiffblueTest {
  /**
   * Test {@link GenericRuntimeException#GenericRuntimeException(String)}.
   *
   * <p>Method under test: {@link GenericRuntimeException#GenericRuntimeException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void GenericRuntimeException.<init>(String)"})
  public void testNewGenericRuntimeException() {
    // Arrange and Act
    GenericRuntimeException actualGenericRuntimeException =
        new GenericRuntimeException("An error occurred");

    // Assert
    assertEquals("An error occurred", actualGenericRuntimeException.getErrorMessage());
    assertNull(actualGenericRuntimeException.getErrorCode());
    assertNull(actualGenericRuntimeException.getLocalizedMessage());
    assertNull(actualGenericRuntimeException.getMessage());
    assertNull(actualGenericRuntimeException.getCause());
    assertEquals(0, actualGenericRuntimeException.getSuppressed().length);
  }

  /**
   * Test {@link GenericRuntimeException#GenericRuntimeException(String, String)}.
   *
   * <p>Method under test: {@link GenericRuntimeException#GenericRuntimeException(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void GenericRuntimeException.<init>(String, String)"})
  public void testNewGenericRuntimeException2() {
    // Arrange and Act
    GenericRuntimeException actualGenericRuntimeException =
        new GenericRuntimeException("An error occurred", "An error occurred");

    // Assert
    assertEquals("An error occurred", actualGenericRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualGenericRuntimeException.getErrorMessage());
    assertNull(actualGenericRuntimeException.getLocalizedMessage());
    assertNull(actualGenericRuntimeException.getMessage());
    assertNull(actualGenericRuntimeException.getCause());
    assertEquals(0, actualGenericRuntimeException.getSuppressed().length);
  }

  /**
   * Test {@link GenericRuntimeException#GenericRuntimeException(String, String, Throwable)}.
   *
   * <p>Method under test: {@link GenericRuntimeException#GenericRuntimeException(String, String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void GenericRuntimeException.<init>(String, String, Throwable)"})
  public void testNewGenericRuntimeException3() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    GenericRuntimeException actualGenericRuntimeException =
        new GenericRuntimeException("An error occurred", "An error occurred", exception);

    // Assert
    assertEquals("An error occurred", actualGenericRuntimeException.getErrorCode());
    assertEquals("An error occurred", actualGenericRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualGenericRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualGenericRuntimeException.getMessage());
    assertEquals(0, actualGenericRuntimeException.getSuppressed().length);
    assertSame(exception, actualGenericRuntimeException.getCause());
  }

  /**
   * Test {@link GenericRuntimeException#GenericRuntimeException(String, Throwable)}.
   *
   * <p>Method under test: {@link GenericRuntimeException#GenericRuntimeException(String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void GenericRuntimeException.<init>(String, Throwable)"})
  public void testNewGenericRuntimeException4() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    GenericRuntimeException actualGenericRuntimeException =
        new GenericRuntimeException("An error occurred", exception);

    // Assert
    assertEquals("An error occurred", actualGenericRuntimeException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualGenericRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualGenericRuntimeException.getMessage());
    assertNull(actualGenericRuntimeException.getErrorCode());
    assertEquals(0, actualGenericRuntimeException.getSuppressed().length);
    assertSame(exception, actualGenericRuntimeException.getCause());
  }

  /**
   * Test {@link GenericRuntimeException#GenericRuntimeException(Throwable)}.
   *
   * <p>Method under test: {@link GenericRuntimeException#GenericRuntimeException(Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void GenericRuntimeException.<init>(Throwable)"})
  public void testNewGenericRuntimeException5() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    GenericRuntimeException actualGenericRuntimeException = new GenericRuntimeException(exception);

    // Assert
    assertEquals("java.lang.Throwable", actualGenericRuntimeException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualGenericRuntimeException.getMessage());
    assertNull(actualGenericRuntimeException.getErrorCode());
    assertNull(actualGenericRuntimeException.getErrorMessage());
    assertEquals(0, actualGenericRuntimeException.getSuppressed().length);
    assertSame(exception, actualGenericRuntimeException.getCause());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link GenericRuntimeException#setErrorCode(String)}
   *   <li>{@link GenericRuntimeException#setErrorMessage(String)}
   *   <li>{@link GenericRuntimeException#getErrorCode()}
   *   <li>{@link GenericRuntimeException#getErrorMessage()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String GenericRuntimeException.getErrorCode()",
    "String GenericRuntimeException.getErrorMessage()",
    "void GenericRuntimeException.setErrorCode(String)",
    "void GenericRuntimeException.setErrorMessage(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    GenericRuntimeException genericRuntimeException =
        new GenericRuntimeException("An error occurred");

    // Act
    genericRuntimeException.setErrorCode("An error occurred");
    genericRuntimeException.setErrorMessage("An error occurred");
    String actualErrorCode = genericRuntimeException.getErrorCode();

    // Assert
    assertEquals("An error occurred", actualErrorCode);
    assertEquals("An error occurred", genericRuntimeException.getErrorMessage());
  }
}
