package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableTaxRateFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableTaxRateFull}
   *   <li>{@link ReadableTaxRateFull#setDescriptions(List)}
   *   <li>{@link ReadableTaxRateFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableTaxRateFull.<init>()",
    "List ReadableTaxRateFull.getDescriptions()",
    "void ReadableTaxRateFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableTaxRateFull actualReadableTaxRateFull = new ReadableTaxRateFull();
    ArrayList<ReadableTaxRateDescription> descriptions = new ArrayList<>();
    actualReadableTaxRateFull.setDescriptions(descriptions);
    List<ReadableTaxRateDescription> actualDescriptions =
        actualReadableTaxRateFull.getDescriptions();

    // Assert
    assertNull(actualReadableTaxRateFull.getCode());
    assertEquals(0, actualReadableTaxRateFull.getPriority());
    assertEquals(0L, actualReadableTaxRateFull.getId().longValue());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
