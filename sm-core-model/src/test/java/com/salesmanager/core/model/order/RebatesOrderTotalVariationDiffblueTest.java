package com.salesmanager.core.model.order;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class RebatesOrderTotalVariationDiffblueTest {
  /**
   * Test new {@link RebatesOrderTotalVariation} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * RebatesOrderTotalVariation}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void RebatesOrderTotalVariation.<init>()"})
  public void testNewRebatesOrderTotalVariation() {
    // Arrange, Act and Assert
    assertNull(new RebatesOrderTotalVariation().getVariations());
  }
}
