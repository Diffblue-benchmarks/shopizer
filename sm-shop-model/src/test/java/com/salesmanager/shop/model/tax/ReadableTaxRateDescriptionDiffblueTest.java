package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableTaxRateDescriptionDiffblueTest {
  /**
   * Test new {@link ReadableTaxRateDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ReadableTaxRateDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableTaxRateDescription.<init>()"})
  public void testNewReadableTaxRateDescription() {
    // Arrange and Act
    ReadableTaxRateDescription actualReadableTaxRateDescription = new ReadableTaxRateDescription();

    // Assert
    assertNull(actualReadableTaxRateDescription.getDescription());
    assertNull(actualReadableTaxRateDescription.getFriendlyUrl());
    assertNull(actualReadableTaxRateDescription.getHighlights());
    assertNull(actualReadableTaxRateDescription.getKeyWords());
    assertNull(actualReadableTaxRateDescription.getMetaDescription());
    assertNull(actualReadableTaxRateDescription.getName());
    assertNull(actualReadableTaxRateDescription.getTitle());
    assertNull(actualReadableTaxRateDescription.getLanguage());
    assertEquals(0L, actualReadableTaxRateDescription.getId().longValue());
  }
}
