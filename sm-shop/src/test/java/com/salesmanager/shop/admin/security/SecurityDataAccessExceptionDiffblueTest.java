package com.salesmanager.shop.admin.security;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SecurityDataAccessExceptionDiffblueTest {
  /**
   * Test {@link SecurityDataAccessException#SecurityDataAccessException(String, Exception)}.
   *
   * <p>Method under test: {@link SecurityDataAccessException#SecurityDataAccessException(String,
   * Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void SecurityDataAccessException.<init>(String)",
    "void SecurityDataAccessException.<init>(String, Exception)"
  })
  public void testNewSecurityDataAccessException() {
    // Arrange
    Exception e = new Exception();

    // Act
    SecurityDataAccessException actualSecurityDataAccessException =
        new SecurityDataAccessException("Msg", e);

    // Assert
    assertEquals(
        "Msg; nested exception is java.lang.Exception",
        actualSecurityDataAccessException.getMessage());
    assertEquals(0, actualSecurityDataAccessException.getSuppressed().length);
    assertSame(e, actualSecurityDataAccessException.getCause());
  }

  /**
   * Test {@link SecurityDataAccessException#SecurityDataAccessException(String)}.
   *
   * <ul>
   *   <li>When {@code Msg}.
   *   <li>Then return Message is {@code Msg}.
   * </ul>
   *
   * <p>Method under test: {@link SecurityDataAccessException#SecurityDataAccessException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void SecurityDataAccessException.<init>(String)",
    "void SecurityDataAccessException.<init>(String, Exception)"
  })
  public void testNewSecurityDataAccessException_whenMsg_thenReturnMessageIsMsg() {
    // Arrange and Act
    SecurityDataAccessException actualSecurityDataAccessException =
        new SecurityDataAccessException("Msg");

    // Assert
    assertEquals("Msg", actualSecurityDataAccessException.getMessage());
    assertNull(actualSecurityDataAccessException.getCause());
    assertEquals(0, actualSecurityDataAccessException.getSuppressed().length);
  }
}
