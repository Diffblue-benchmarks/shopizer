package com.salesmanager.core.model.system.credentials;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class DbCredentialsDiffblueTest {
  /**
   * Test new {@link DbCredentials} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link DbCredentials}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void DbCredentials.<init>()"})
  public void testNewDbCredentials() {
    // Arrange and Act
    DbCredentials actualDbCredentials = new DbCredentials();

    // Assert
    assertNull(actualDbCredentials.getPassword());
    assertNull(actualDbCredentials.getUserName());
  }
}
