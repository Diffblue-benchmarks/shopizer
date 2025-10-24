package com.salesmanager.shop.model.user;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserPasswordDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link UserPassword}
   *   <li>{@link UserPassword#setChangePassword(String)}
   *   <li>{@link UserPassword#setPassword(String)}
   *   <li>{@link UserPassword#getChangePassword()}
   *   <li>{@link UserPassword#getPassword()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void UserPassword.<init>()",
    "String UserPassword.getChangePassword()",
    "String UserPassword.getPassword()",
    "void UserPassword.setChangePassword(String)",
    "void UserPassword.setPassword(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    UserPassword actualUserPassword = new UserPassword();
    actualUserPassword.setChangePassword("iloveyou");
    actualUserPassword.setPassword("iloveyou");
    String actualChangePassword = actualUserPassword.getChangePassword();

    // Assert
    assertEquals("iloveyou", actualChangePassword);
    assertEquals("iloveyou", actualUserPassword.getPassword());
  }
}
