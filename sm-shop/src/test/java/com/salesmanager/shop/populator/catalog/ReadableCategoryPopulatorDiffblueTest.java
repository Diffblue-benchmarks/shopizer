package com.salesmanager.shop.populator.catalog;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCategoryPopulatorDiffblueTest {
  /**
   * Test {@link ReadableCategoryPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableCategoryPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.category.ReadableCategory ReadableCategoryPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableCategoryPopulator().createTarget());
  }

  /**
   * Test new {@link ReadableCategoryPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableCategoryPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableCategoryPopulator.<init>()"})
  public void testNewReadableCategoryPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadableCategoryPopulator().getLocale());
  }
}
