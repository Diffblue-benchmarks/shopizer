package com.salesmanager.shop.model.catalog.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CatalogEntryEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CatalogEntryEntity}
   *   <li>{@link CatalogEntryEntity#setCatalog(String)}
   *   <li>{@link CatalogEntryEntity#setVisible(boolean)}
   *   <li>{@link CatalogEntryEntity#getCatalog()}
   *   <li>{@link CatalogEntryEntity#isVisible()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CatalogEntryEntity.<init>()",
    "String CatalogEntryEntity.getCatalog()",
    "boolean CatalogEntryEntity.isVisible()",
    "void CatalogEntryEntity.setCatalog(String)",
    "void CatalogEntryEntity.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CatalogEntryEntity actualCatalogEntryEntity = new CatalogEntryEntity();
    actualCatalogEntryEntity.setCatalog("Catalog");
    actualCatalogEntryEntity.setVisible(true);
    String actualCatalog = actualCatalogEntryEntity.getCatalog();
    boolean actualIsVisibleResult = actualCatalogEntryEntity.isVisible();

    // Assert
    assertEquals("Catalog", actualCatalog);
    assertEquals(0L, actualCatalogEntryEntity.getId().longValue());
    assertTrue(actualIsVisibleResult);
  }
}
