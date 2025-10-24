package com.salesmanager.shop.model.catalog.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCatalogListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCatalogList}
   *   <li>{@link ReadableCatalogList#setCatalogs(List)}
   *   <li>{@link ReadableCatalogList#getCatalogs()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCatalogList.<init>()",
    "List ReadableCatalogList.getCatalogs()",
    "void ReadableCatalogList.setCatalogs(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCatalogList actualReadableCatalogList = new ReadableCatalogList();
    ArrayList<ReadableCatalog> catalogs = new ArrayList<>();
    actualReadableCatalogList.setCatalogs(catalogs);
    List<ReadableCatalog> actualCatalogs = actualReadableCatalogList.getCatalogs();

    // Assert
    assertEquals(0, actualReadableCatalogList.getNumber());
    assertEquals(0, actualReadableCatalogList.getRecordsFiltered());
    assertEquals(0, actualReadableCatalogList.getTotalPages());
    assertEquals(0L, actualReadableCatalogList.getRecordsTotal());
    assertTrue(actualCatalogs.isEmpty());
    assertSame(catalogs, actualCatalogs);
  }
}
