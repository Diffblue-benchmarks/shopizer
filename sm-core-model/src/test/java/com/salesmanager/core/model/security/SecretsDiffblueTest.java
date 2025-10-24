package com.salesmanager.core.model.security;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SecretsDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Secrets}
   *   <li>{@link Secrets#setPassword(String)}
   *   <li>{@link Secrets#setUserName(String)}
   *   <li>{@link Secrets#getPassword()}
   *   <li>{@link Secrets#getUserName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Secrets.<init>()",
    "String Secrets.getPassword()",
    "String Secrets.getUserName()",
    "void Secrets.setPassword(String)",
    "void Secrets.setUserName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Secrets actualSecrets = new Secrets();
    actualSecrets.setPassword("iloveyou");
    actualSecrets.setUserName("janedoe");
    String actualPassword = actualSecrets.getPassword();

    // Assert
    assertEquals("iloveyou", actualPassword);
    assertEquals("janedoe", actualSecrets.getUserName());
  }
}
