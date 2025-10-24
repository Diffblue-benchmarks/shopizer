package com.salesmanager.core.model.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserContextDiffblueTest {
  /**
   * Test {@link UserContext#create()}.
   *
   * <p>Method under test: {@link UserContext#create()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"UserContext UserContext.create()"})
  public void testCreate() {
    // Arrange, Act and Assert
    assertNull(UserContext.create().getIpAddress());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link UserContext#setIpAddress(String)}
   *   <li>{@link UserContext#getIpAddress()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String UserContext.getIpAddress()", "void UserContext.setIpAddress(String)"})
  public void testGettersAndSetters() {
    // Arrange
    UserContext createResult = UserContext.create();

    // Act
    createResult.setIpAddress("42 Main St");

    // Assert
    assertEquals("42 Main St", createResult.getIpAddress());
  }
}
