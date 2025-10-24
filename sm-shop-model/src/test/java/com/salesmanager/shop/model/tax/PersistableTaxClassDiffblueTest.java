package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableTaxClassDiffblueTest {
  /**
   * Test new {@link PersistableTaxClass} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PersistableTaxClass}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableTaxClass.<init>()"})
  public void testNewPersistableTaxClass() {
    // Arrange and Act
    PersistableTaxClass actualPersistableTaxClass = new PersistableTaxClass();

    // Assert
    assertNull(actualPersistableTaxClass.getCode());
    assertNull(actualPersistableTaxClass.getName());
    assertNull(actualPersistableTaxClass.getStore());
    assertEquals(0L, actualPersistableTaxClass.getId().longValue());
  }
}
