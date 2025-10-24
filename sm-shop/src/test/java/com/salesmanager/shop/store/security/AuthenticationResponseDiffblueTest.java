package com.salesmanager.shop.store.security;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AuthenticationResponseDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link AuthenticationResponse#AuthenticationResponse()}
   *   <li>{@link AuthenticationResponse#getToken()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationResponse.<init>()",
    "String AuthenticationResponse.getToken()"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AuthenticationResponse actualAuthenticationResponse = new AuthenticationResponse();

    // Assert
    assertNull(actualAuthenticationResponse.getToken());
    assertEquals(0L, actualAuthenticationResponse.getId().longValue());
  }

  /**
   * Test {@link AuthenticationResponse#AuthenticationResponse(Long, String)}.
   *
   * <p>Method under test: {@link AuthenticationResponse#AuthenticationResponse(Long, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuthenticationResponse.<init>(Long, String)"})
  public void testNewAuthenticationResponse() {
    // Arrange and Act
    AuthenticationResponse actualAuthenticationResponse = new AuthenticationResponse(1L, "ABC123");

    // Assert
    assertEquals("ABC123", actualAuthenticationResponse.getToken());
    assertEquals(1L, actualAuthenticationResponse.getId().longValue());
  }
}
