package com.salesmanager.shop.model.catalog.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCatalogDiffblueTest {
  /**
   * Test new {@link PersistableCatalog} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PersistableCatalog}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableCatalog.<init>()"})
  public void testNewPersistableCatalog() {
    // Arrange and Act
    PersistableCatalog actualPersistableCatalog = new PersistableCatalog();

    // Assert
    assertNull(actualPersistableCatalog.getCode());
    assertEquals(0L, actualPersistableCatalog.getId().longValue());
    assertFalse(actualPersistableCatalog.isDefaultCatalog());
    assertFalse(actualPersistableCatalog.isVisible());
  }
}
