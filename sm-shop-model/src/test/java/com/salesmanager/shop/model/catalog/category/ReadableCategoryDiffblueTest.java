package com.salesmanager.shop.model.catalog.category;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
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

public class ReadableCategoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCategory}
   *   <li>{@link ReadableCategory#setChildren(List)}
   *   <li>{@link ReadableCategory#setDescription(CategoryDescription)}
   *   <li>{@link ReadableCategory#setProductCount(int)}
   *   <li>{@link ReadableCategory#setStore(String)}
   *   <li>{@link ReadableCategory#getChildren()}
   *   <li>{@link ReadableCategory#getDescription()}
   *   <li>{@link ReadableCategory#getProductCount()}
   *   <li>{@link ReadableCategory#getStore()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCategory.<init>()",
    "List ReadableCategory.getChildren()",
    "CategoryDescription ReadableCategory.getDescription()",
    "int ReadableCategory.getProductCount()",
    "String ReadableCategory.getStore()",
    "void ReadableCategory.setChildren(List)",
    "void ReadableCategory.setDescription(CategoryDescription)",
    "void ReadableCategory.setProductCount(int)",
    "void ReadableCategory.setStore(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCategory actualReadableCategory = new ReadableCategory();
    ArrayList<ReadableCategory> children = new ArrayList<>();
    actualReadableCategory.setChildren(children);
    CategoryDescription description = new CategoryDescription();
    actualReadableCategory.setDescription(description);
    actualReadableCategory.setProductCount(3);
    actualReadableCategory.setStore("Store");
    List<ReadableCategory> actualChildren = actualReadableCategory.getChildren();
    CategoryDescription actualDescription = actualReadableCategory.getDescription();
    int actualProductCount = actualReadableCategory.getProductCount();

    // Assert
    assertEquals("Store", actualReadableCategory.getStore());
    assertNull(actualReadableCategory.getParent());
    assertNull(actualReadableCategory.getCode());
    assertNull(actualReadableCategory.getLineage());
    assertEquals(0, actualReadableCategory.getDepth());
    assertEquals(0, actualReadableCategory.getSortOrder());
    assertEquals(0L, actualReadableCategory.getId().longValue());
    assertEquals(3, actualProductCount);
    assertFalse(actualReadableCategory.isFeatured());
    assertFalse(actualReadableCategory.isVisible());
    assertTrue(actualChildren.isEmpty());
    assertSame(description, actualDescription);
    assertSame(children, actualChildren);
  }
}
