package com.salesmanager.shop.model.catalog.manufacturer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ManufacturerDescriptionDiffblueTest {
  /**
   * Test new {@link ManufacturerDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ManufacturerDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ManufacturerDescription.<init>()"})
  public void testNewManufacturerDescription() {
    // Arrange and Act
    ManufacturerDescription actualManufacturerDescription = new ManufacturerDescription();

    // Assert
    assertNull(actualManufacturerDescription.getDescription());
    assertNull(actualManufacturerDescription.getFriendlyUrl());
    assertNull(actualManufacturerDescription.getHighlights());
    assertNull(actualManufacturerDescription.getKeyWords());
    assertNull(actualManufacturerDescription.getMetaDescription());
    assertNull(actualManufacturerDescription.getName());
    assertNull(actualManufacturerDescription.getTitle());
    assertNull(actualManufacturerDescription.getLanguage());
    assertEquals(0L, actualManufacturerDescription.getId().longValue());
  }
}
