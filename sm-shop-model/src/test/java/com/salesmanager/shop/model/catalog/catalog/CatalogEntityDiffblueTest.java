package com.salesmanager.shop.model.catalog.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CatalogEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CatalogEntity}
   *   <li>{@link CatalogEntity#setCode(String)}
   *   <li>{@link CatalogEntity#setDefaultCatalog(boolean)}
   *   <li>{@link CatalogEntity#setVisible(boolean)}
   *   <li>{@link CatalogEntity#getCode()}
   *   <li>{@link CatalogEntity#isDefaultCatalog()}
   *   <li>{@link CatalogEntity#isVisible()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CatalogEntity.<init>()",
    "String CatalogEntity.getCode()",
    "boolean CatalogEntity.isDefaultCatalog()",
    "boolean CatalogEntity.isVisible()",
    "void CatalogEntity.setCode(String)",
    "void CatalogEntity.setDefaultCatalog(boolean)",
    "void CatalogEntity.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CatalogEntity actualCatalogEntity = new CatalogEntity();
    actualCatalogEntity.setCode("Code");
    actualCatalogEntity.setDefaultCatalog(true);
    actualCatalogEntity.setVisible(true);
    String actualCode = actualCatalogEntity.getCode();
    boolean actualIsDefaultCatalogResult = actualCatalogEntity.isDefaultCatalog();
    boolean actualIsVisibleResult = actualCatalogEntity.isVisible();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(0L, actualCatalogEntity.getId().longValue());
    assertTrue(actualIsDefaultCatalogResult);
    assertTrue(actualIsVisibleResult);
  }
}
