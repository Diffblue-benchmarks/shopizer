package com.salesmanager.core.utils;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CloneUtilsDiffblueTest {
  /**
   * Test {@link CloneUtils#clone(Date)} with {@code Date}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CloneUtils#clone(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date CloneUtils.clone(Date)"})
  public void testCloneWithDate_whenNull_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(CloneUtils.clone(null));
  }
}
