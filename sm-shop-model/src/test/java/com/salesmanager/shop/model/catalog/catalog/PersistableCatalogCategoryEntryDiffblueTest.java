package com.salesmanager.shop.model.catalog.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCatalogCategoryEntryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCatalogCategoryEntry}
   *   <li>{@link PersistableCatalogCategoryEntry#setCategoryCode(String)}
   *   <li>{@link PersistableCatalogCategoryEntry#setProductCode(String)}
   *   <li>{@link PersistableCatalogCategoryEntry#getCategoryCode()}
   *   <li>{@link PersistableCatalogCategoryEntry#getProductCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCatalogCategoryEntry.<init>()",
    "String PersistableCatalogCategoryEntry.getCategoryCode()",
    "String PersistableCatalogCategoryEntry.getProductCode()",
    "void PersistableCatalogCategoryEntry.setCategoryCode(String)",
    "void PersistableCatalogCategoryEntry.setProductCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCatalogCategoryEntry actualPersistableCatalogCategoryEntry =
        new PersistableCatalogCategoryEntry();
    actualPersistableCatalogCategoryEntry.setCategoryCode("Category Code");
    actualPersistableCatalogCategoryEntry.setProductCode("Product Code");
    String actualCategoryCode = actualPersistableCatalogCategoryEntry.getCategoryCode();

    // Assert
    assertEquals("Category Code", actualCategoryCode);
    assertEquals("Product Code", actualPersistableCatalogCategoryEntry.getProductCode());
    assertNull(actualPersistableCatalogCategoryEntry.getCatalog());
    assertEquals(0L, actualPersistableCatalogCategoryEntry.getId().longValue());
    assertFalse(actualPersistableCatalogCategoryEntry.isVisible());
  }
}
