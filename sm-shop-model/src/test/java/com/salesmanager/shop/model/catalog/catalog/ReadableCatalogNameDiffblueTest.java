package com.salesmanager.shop.model.catalog.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCatalogNameDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCatalogName}
   *   <li>{@link ReadableCatalogName#setCreationDate(String)}
   *   <li>{@link ReadableCatalogName#getCreationDate()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCatalogName.<init>()",
    "String ReadableCatalogName.getCreationDate()",
    "void ReadableCatalogName.setCreationDate(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCatalogName actualReadableCatalogName = new ReadableCatalogName();
    actualReadableCatalogName.setCreationDate("2020-03-01");

    // Assert
    assertEquals("2020-03-01", actualReadableCatalogName.getCreationDate());
    assertNull(actualReadableCatalogName.getCode());
    assertEquals(0L, actualReadableCatalogName.getId().longValue());
    assertFalse(actualReadableCatalogName.isDefaultCatalog());
    assertFalse(actualReadableCatalogName.isVisible());
  }
}
