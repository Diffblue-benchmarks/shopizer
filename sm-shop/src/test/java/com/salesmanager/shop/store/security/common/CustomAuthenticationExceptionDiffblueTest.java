package com.salesmanager.shop.store.security.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomAuthenticationExceptionDiffblueTest {
  /**
   * Test {@link CustomAuthenticationException#CustomAuthenticationException(String)}.
   *
   * <p>Method under test: {@link
   * CustomAuthenticationException#CustomAuthenticationException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomAuthenticationException.<init>(String)"})
  public void testNewCustomAuthenticationException() {
    // Arrange and Act
    CustomAuthenticationException actualCustomAuthenticationException =
        new CustomAuthenticationException("Msg");

    // Assert
    assertEquals("Msg", actualCustomAuthenticationException.getMessage());
    assertNull(actualCustomAuthenticationException.getCause());
    assertEquals(0, actualCustomAuthenticationException.getSuppressed().length);
  }
}
