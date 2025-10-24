package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ConstraintExceptionDiffblueTest {
  /**
   * Test {@link ConstraintException#ConstraintException(String)}.
   *
   * <p>Method under test: {@link ConstraintException#ConstraintException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ConstraintException.<init>(String)"})
  public void testNewConstraintException() {
    // Arrange and Act
    ConstraintException actualConstraintException = new ConstraintException("An error occurred");

    // Assert
    assertEquals("506", actualConstraintException.getErrorCode());
    assertEquals("An error occurred", actualConstraintException.getErrorMessage());
    assertNull(actualConstraintException.getLocalizedMessage());
    assertNull(actualConstraintException.getMessage());
    assertNull(actualConstraintException.getCause());
    assertEquals(0, actualConstraintException.getSuppressed().length);
  }

  /**
   * Test {@link ConstraintException#ConstraintException(String, Throwable)}.
   *
   * <p>Method under test: {@link ConstraintException#ConstraintException(String, Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ConstraintException.<init>(String, Throwable)"})
  public void testNewConstraintException2() {
    // Arrange
    Throwable exception = new Throwable();

    // Act
    ConstraintException actualConstraintException =
        new ConstraintException("An error occurred", exception);

    // Assert
    assertEquals("506", actualConstraintException.getErrorCode());
    assertEquals("An error occurred", actualConstraintException.getErrorMessage());
    assertEquals("java.lang.Throwable", actualConstraintException.getLocalizedMessage());
    assertEquals("java.lang.Throwable", actualConstraintException.getMessage());
    assertEquals(0, actualConstraintException.getSuppressed().length);
    assertSame(exception, actualConstraintException.getCause());
  }
}
