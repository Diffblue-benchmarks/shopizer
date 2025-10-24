package com.salesmanager.shop.store.security;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ResetPasswordRequestDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ResetPasswordRequest#ResetPasswordRequest()}
   *   <li>{@link ResetPasswordRequest#setReturnUrl(String)}
   *   <li>{@link ResetPasswordRequest#setUsername(String)}
   *   <li>{@link ResetPasswordRequest#getReturnUrl()}
   *   <li>{@link ResetPasswordRequest#getUsername()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ResetPasswordRequest.<init>()",
    "String ResetPasswordRequest.getReturnUrl()",
    "String ResetPasswordRequest.getUsername()",
    "void ResetPasswordRequest.setReturnUrl(String)",
    "void ResetPasswordRequest.setUsername(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ResetPasswordRequest actualResetPasswordRequest = new ResetPasswordRequest();
    actualResetPasswordRequest.setReturnUrl("https://example.org/example");
    actualResetPasswordRequest.setUsername("janedoe");
    String actualReturnUrl = actualResetPasswordRequest.getReturnUrl();

    // Assert
    assertEquals("https://example.org/example", actualReturnUrl);
    assertEquals("janedoe", actualResetPasswordRequest.getUsername());
  }

  /**
   * Test {@link ResetPasswordRequest#ResetPasswordRequest(String)}.
   *
   * <p>Method under test: {@link ResetPasswordRequest#ResetPasswordRequest(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ResetPasswordRequest.<init>(String)"})
  public void testNewResetPasswordRequest() {
    // Arrange and Act
    ResetPasswordRequest actualResetPasswordRequest = new ResetPasswordRequest("janedoe");

    // Assert
    assertEquals("janedoe", actualResetPasswordRequest.getUsername());
    assertNull(actualResetPasswordRequest.getReturnUrl());
  }
}
