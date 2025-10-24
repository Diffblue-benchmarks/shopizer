package com.salesmanager.shop.model.user;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserDiffblueTest {
  /**
   * Test new {@link User} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link User}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void User.<init>()"})
  public void testNewUser() {
    // Arrange, Act and Assert
    assertEquals(0L, new User().getId().longValue());
  }
}
