package com.salesmanager.shop.store.security.services;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CredentialsExceptionDiffblueTest {
  /**
   * Test {@link CredentialsException#CredentialsException(String)}.
   *
   * <ul>
   *   <li>When {@code An error occurred}.
   *   <li>Then return Cause is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CredentialsException#CredentialsException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CredentialsException.<init>(String)",
    "void CredentialsException.<init>(String, Exception)"
  })
  public void testNewCredentialsException_whenAnErrorOccurred_thenReturnCauseIsNull() {
    // Arrange and Act
    CredentialsException actualCredentialsException = new CredentialsException("An error occurred");

    // Assert
    assertEquals("An error occurred", actualCredentialsException.getMessage());
    assertNull(actualCredentialsException.getCause());
    assertEquals(0, actualCredentialsException.getSuppressed().length);
  }

  /**
   * Test {@link CredentialsException#CredentialsException(String, Exception)}.
   *
   * <ul>
   *   <li>When {@link Exception#Exception()}.
   *   <li>Then return Cause is {@link Exception#Exception()}.
   * </ul>
   *
   * <p>Method under test: {@link CredentialsException#CredentialsException(String, Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CredentialsException.<init>(String)",
    "void CredentialsException.<init>(String, Exception)"
  })
  public void testNewCredentialsException_whenException_thenReturnCauseIsException() {
    // Arrange
    Exception e = new Exception();

    // Act
    CredentialsException actualCredentialsException =
        new CredentialsException("An error occurred", e);

    // Assert
    assertEquals("An error occurred", actualCredentialsException.getMessage());
    assertEquals(0, actualCredentialsException.getSuppressed().length);
    assertSame(e, actualCredentialsException.getCause());
  }
}
