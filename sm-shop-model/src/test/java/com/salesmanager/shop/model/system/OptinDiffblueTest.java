package com.salesmanager.shop.model.system;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OptinDiffblueTest {
  /**
   * Test new {@link Optin} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link Optin}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Optin.<init>()"})
  public void testNewOptin() {
    // Arrange, Act and Assert
    assertEquals(0L, new Optin().getId().longValue());
  }
}
