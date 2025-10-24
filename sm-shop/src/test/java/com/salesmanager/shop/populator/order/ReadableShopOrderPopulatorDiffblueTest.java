package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShopOrderPopulatorDiffblueTest {
  /**
   * Test {@link ReadableShopOrderPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableShopOrderPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.ReadableShopOrder ReadableShopOrderPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableShopOrderPopulator().createTarget());
  }

  /**
   * Test new {@link ReadableShopOrderPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ReadableShopOrderPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableShopOrderPopulator.<init>()"})
  public void testNewReadableShopOrderPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadableShopOrderPopulator().getLocale());
  }
}
