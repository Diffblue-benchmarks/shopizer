package com.salesmanager.shop.store.security;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AuthenticationRequestDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link AuthenticationRequest#AuthenticationRequest()}
   *   <li>{@link AuthenticationRequest#setPassword(String)}
   *   <li>{@link AuthenticationRequest#setUsername(String)}
   *   <li>{@link AuthenticationRequest#getPassword()}
   *   <li>{@link AuthenticationRequest#getUsername()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AuthenticationRequest.<init>()",
    "String AuthenticationRequest.getPassword()",
    "String AuthenticationRequest.getUsername()",
    "void AuthenticationRequest.setPassword(String)",
    "void AuthenticationRequest.setUsername(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AuthenticationRequest actualAuthenticationRequest = new AuthenticationRequest();
    actualAuthenticationRequest.setPassword("iloveyou");
    actualAuthenticationRequest.setUsername("janedoe");
    String actualPassword = actualAuthenticationRequest.getPassword();

    // Assert
    assertEquals("iloveyou", actualPassword);
    assertEquals("janedoe", actualAuthenticationRequest.getUsername());
  }

  /**
   * Test {@link AuthenticationRequest#AuthenticationRequest(String, String)}.
   *
   * <p>Method under test: {@link AuthenticationRequest#AuthenticationRequest(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuthenticationRequest.<init>(String, String)"})
  public void testNewAuthenticationRequest() {
    // Arrange and Act
    AuthenticationRequest actualAuthenticationRequest =
        new AuthenticationRequest("janedoe", "iloveyou");

    // Assert
    assertEquals("iloveyou", actualAuthenticationRequest.getPassword());
    assertEquals("janedoe", actualAuthenticationRequest.getUsername());
  }
}
