package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class TaxRateDescriptionDiffblueTest {
  /**
   * Test new {@link TaxRateDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link TaxRateDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TaxRateDescription.<init>()"})
  public void testNewTaxRateDescription() {
    // Arrange and Act
    TaxRateDescription actualTaxRateDescription = new TaxRateDescription();

    // Assert
    assertNull(actualTaxRateDescription.getDescription());
    assertNull(actualTaxRateDescription.getFriendlyUrl());
    assertNull(actualTaxRateDescription.getHighlights());
    assertNull(actualTaxRateDescription.getKeyWords());
    assertNull(actualTaxRateDescription.getMetaDescription());
    assertNull(actualTaxRateDescription.getName());
    assertNull(actualTaxRateDescription.getTitle());
    assertNull(actualTaxRateDescription.getLanguage());
    assertEquals(0L, actualTaxRateDescription.getId().longValue());
  }
}
