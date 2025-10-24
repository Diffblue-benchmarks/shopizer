package com.salesmanager.shop.store.security;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PasswordRequestDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PasswordRequest}
   *   <li>{@link PasswordRequest#setCurrent(String)}
   *   <li>{@link PasswordRequest#setRepeatPassword(String)}
   *   <li>{@link PasswordRequest#getCurrent()}
   *   <li>{@link PasswordRequest#getRepeatPassword()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PasswordRequest.<init>()",
    "String PasswordRequest.getCurrent()",
    "String PasswordRequest.getRepeatPassword()",
    "void PasswordRequest.setCurrent(String)",
    "void PasswordRequest.setRepeatPassword(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PasswordRequest actualPasswordRequest = new PasswordRequest();
    actualPasswordRequest.setCurrent("Current");
    actualPasswordRequest.setRepeatPassword("iloveyou");
    String actualCurrent = actualPasswordRequest.getCurrent();

    // Assert
    assertEquals("Current", actualCurrent);
    assertEquals("iloveyou", actualPasswordRequest.getRepeatPassword());
    assertNull(actualPasswordRequest.getPassword());
    assertNull(actualPasswordRequest.getUsername());
  }
}
