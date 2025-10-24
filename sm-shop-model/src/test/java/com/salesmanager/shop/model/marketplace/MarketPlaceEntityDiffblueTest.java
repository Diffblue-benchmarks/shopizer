package com.salesmanager.shop.model.marketplace;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class MarketPlaceEntityDiffblueTest {
  /**
   * Test new {@link MarketPlaceEntity} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link MarketPlaceEntity}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MarketPlaceEntity.<init>()"})
  public void testNewMarketPlaceEntity() {
    // Arrange, Act and Assert
    assertEquals(0L, new MarketPlaceEntity().getId().longValue());
  }
}
