package com.salesmanager.core.model.system.credentials;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CredentialsDiffblueTest {
  /**
   * Test {@link Credentials#getUserName()}.
   *
   * <p>Method under test: {@link Credentials#getUserName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String Credentials.getUserName()"})
  public void testGetUserName() {
    // Arrange, Act and Assert
    assertNull(new DbCredentials().getUserName());
  }

  /**
   * Test {@link Credentials#setUserName(String)}.
   *
   * <p>Method under test: {@link Credentials#setUserName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Credentials.setUserName(String)"})
  public void testSetUserName() {
    // Arrange
    DbCredentials dbCredentials = new DbCredentials();

    // Act
    dbCredentials.setUserName("janedoe");

    // Assert
    assertEquals("janedoe", dbCredentials.getUserName());
  }

  /**
   * Test {@link Credentials#getPassword()}.
   *
   * <p>Method under test: {@link Credentials#getPassword()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String Credentials.getPassword()"})
  public void testGetPassword() {
    // Arrange, Act and Assert
    assertNull(new DbCredentials().getPassword());
  }

  /**
   * Test {@link Credentials#setPassword(String)}.
   *
   * <p>Method under test: {@link Credentials#setPassword(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Credentials.setPassword(String)"})
  public void testSetPassword() {
    // Arrange
    DbCredentials dbCredentials = new DbCredentials();

    // Act
    dbCredentials.setPassword("iloveyou");

    // Assert
    assertEquals("iloveyou", dbCredentials.getPassword());
  }
}
