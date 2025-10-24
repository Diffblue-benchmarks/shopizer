package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableTaxClassDiffblueTest {
  /**
   * Test new {@link ReadableTaxClass} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableTaxClass}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableTaxClass.<init>()"})
  public void testNewReadableTaxClass() {
    // Arrange and Act
    ReadableTaxClass actualReadableTaxClass = new ReadableTaxClass();

    // Assert
    assertNull(actualReadableTaxClass.getCode());
    assertNull(actualReadableTaxClass.getName());
    assertNull(actualReadableTaxClass.getStore());
    assertEquals(0L, actualReadableTaxClass.getId().longValue());
  }
}
