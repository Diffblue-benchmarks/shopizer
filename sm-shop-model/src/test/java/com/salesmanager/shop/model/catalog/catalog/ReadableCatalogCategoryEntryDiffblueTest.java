package com.salesmanager.shop.model.catalog.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.category.Category;
import com.salesmanager.shop.model.catalog.category.CategoryDescription;
import com.salesmanager.shop.model.catalog.category.ReadableCategory;
import java.util.ArrayList;
import org.junit.Test;

public class ReadableCatalogCategoryEntryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCatalogCategoryEntry}
   *   <li>{@link ReadableCatalogCategoryEntry#setCategory(ReadableCategory)}
   *   <li>{@link ReadableCatalogCategoryEntry#setCreationDate(String)}
   *   <li>{@link ReadableCatalogCategoryEntry#getCategory()}
   *   <li>{@link ReadableCatalogCategoryEntry#getCreationDate()}
   * </ul>
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCatalogCategoryEntry.<init>()",
    "ReadableCategory ReadableCatalogCategoryEntry.getCategory()",
    "String ReadableCatalogCategoryEntry.getCreationDate()",
    "void ReadableCatalogCategoryEntry.setCategory(ReadableCategory)",
    "void ReadableCatalogCategoryEntry.setCreationDate(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCatalogCategoryEntry actualReadableCatalogCategoryEntry =
        new ReadableCatalogCategoryEntry();
    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);
    ReadableCategory category = new ReadableCategory();
    category.setChildren(new ArrayList<>());
    category.setCode("Code");
    category.setDepth(2);
    category.setDescription(new CategoryDescription());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setParent(parent);
    category.setProductCount(3);
    category.setSortOrder(1);
    category.setStore("Store");
    category.setVisible(true);
    actualReadableCatalogCategoryEntry.setCategory(category);
    actualReadableCatalogCategoryEntry.setCreationDate("2020-03-01");
    ReadableCategory actualCategory = actualReadableCatalogCategoryEntry.getCategory();

    // Assert
    assertEquals("2020-03-01", actualReadableCatalogCategoryEntry.getCreationDate());
    assertNull(actualReadableCatalogCategoryEntry.getCatalog());
    assertEquals(0L, actualReadableCatalogCategoryEntry.getId().longValue());
    assertFalse(actualReadableCatalogCategoryEntry.isVisible());
    assertSame(category, actualCategory);
  }
}
