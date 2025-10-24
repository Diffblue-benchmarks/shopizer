package com.salesmanager.shop.populator.references;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCountryPopulatorDiffblueTest {
  /**
   * Test {@link ReadableCountryPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableCountryPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.references.ReadableCountry ReadableCountryPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableCountryPopulator().createTarget());
  }

  /**
   * Test new {@link ReadableCountryPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableCountryPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableCountryPopulator.<init>()"})
  public void testNewReadableCountryPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadableCountryPopulator().getLocale());
  }
}
