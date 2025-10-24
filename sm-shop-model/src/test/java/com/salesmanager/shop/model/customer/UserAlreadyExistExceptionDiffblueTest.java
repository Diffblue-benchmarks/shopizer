package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserAlreadyExistExceptionDiffblueTest {
  /**
   * Test {@link UserAlreadyExistException#UserAlreadyExistException(String)}.
   *
   * <p>Method under test: {@link UserAlreadyExistException#UserAlreadyExistException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserAlreadyExistException.<init>(String)"})
  public void testNewUserAlreadyExistException() {
    // Arrange and Act
    UserAlreadyExistException actualUserAlreadyExistException =
        new UserAlreadyExistException("An error occurred");

    // Assert
    assertEquals("An error occurred", actualUserAlreadyExistException.getMessage());
    assertNull(actualUserAlreadyExistException.getCause());
    assertEquals(0, actualUserAlreadyExistException.getSuppressed().length);
  }
}
