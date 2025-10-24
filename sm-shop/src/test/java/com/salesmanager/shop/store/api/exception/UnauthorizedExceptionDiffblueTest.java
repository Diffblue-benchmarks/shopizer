package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UnauthorizedExceptionDiffblueTest {
  /**
   * Test {@link UnauthorizedException#UnauthorizedException()}.
   *
   * <p>Method under test: {@link UnauthorizedException#UnauthorizedException()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UnauthorizedException.<init>()"})
  public void testNewUnauthorizedException() {
    // Arrange and Act
    UnauthorizedException actualUnauthorizedException = new UnauthorizedException();

    // Assert
    assertEquals("Not authorized", actualUnauthorizedException.getErrorMessage());
    assertNull(actualUnauthorizedException.getErrorCode());
    assertNull(actualUnauthorizedException.getLocalizedMessage());
    assertNull(actualUnauthorizedException.getMessage());
    assertNull(actualUnauthorizedException.getCause());
    assertEquals(0, actualUnauthorizedException.getSuppressed().length);
  }

  /**
   * Test {@link UnauthorizedException#UnauthorizedException(String)}.
   *
   * <p>Method under test: {@link UnauthorizedException#UnauthorizedException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UnauthorizedException.<init>(String)"})
  public void testNewUnauthorizedException2() {
    // Arrange and Act
    UnauthorizedException actualUnauthorizedException =
        new UnauthorizedException("An error occurred");

    // Assert
    assertEquals("401", actualUnauthorizedException.getErrorCode());
    assertEquals("An error occurred", actualUnauthorizedException.getErrorMessage());
    assertNull(actualUnauthorizedException.getLocalizedMessage());
    assertNull(actualUnauthorizedException.getMessage());
    assertNull(actualUnauthorizedException.getCause());
    assertEquals(0, actualUnauthorizedException.getSuppressed().length);
  }

  /**
   * Test {@link UnauthorizedException#UnauthorizedException(String, String)}.
   *
   * <p>Method under test: {@link UnauthorizedException#UnauthorizedException(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UnauthorizedException.<init>(String, String)"})
  public void testNewUnauthorizedException3() {
    // Arrange and Act
    UnauthorizedException actualUnauthorizedException =
        new UnauthorizedException("An error occurred", "An error occurred");

    // Assert
    assertEquals("An error occurred", actualUnauthorizedException.getErrorCode());
    assertEquals("An error occurred", actualUnauthorizedException.getErrorMessage());
    assertNull(actualUnauthorizedException.getLocalizedMessage());
    assertNull(actualUnauthorizedException.getMessage());
    assertNull(actualUnauthorizedException.getCause());
    assertEquals(0, actualUnauthorizedException.getSuppressed().length);
  }
}
