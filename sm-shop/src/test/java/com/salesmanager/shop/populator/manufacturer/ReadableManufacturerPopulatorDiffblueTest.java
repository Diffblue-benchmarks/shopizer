package com.salesmanager.shop.populator.manufacturer;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableManufacturerPopulatorDiffblueTest {
  /**
   * Test {@link ReadableManufacturerPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableManufacturerPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.manufacturer.ReadableManufacturer ReadableManufacturerPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableManufacturerPopulator().createTarget());
  }

  /**
   * Test new {@link ReadableManufacturerPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ReadableManufacturerPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableManufacturerPopulator.<init>()"})
  public void testNewReadableManufacturerPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadableManufacturerPopulator().getLocale());
  }
}
