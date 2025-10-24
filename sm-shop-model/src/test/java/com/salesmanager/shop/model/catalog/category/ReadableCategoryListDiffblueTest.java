package com.salesmanager.shop.model.catalog.category;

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

public class ReadableCategoryListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCategoryList}
   *   <li>{@link ReadableCategoryList#setCategories(List)}
   *   <li>{@link ReadableCategoryList#getCategories()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCategoryList.<init>()",
    "List ReadableCategoryList.getCategories()",
    "void ReadableCategoryList.setCategories(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCategoryList actualReadableCategoryList = new ReadableCategoryList();
    ArrayList<ReadableCategory> categories = new ArrayList<>();
    actualReadableCategoryList.setCategories(categories);
    List<ReadableCategory> actualCategories = actualReadableCategoryList.getCategories();

    // Assert
    assertEquals(0, actualReadableCategoryList.getNumber());
    assertEquals(0, actualReadableCategoryList.getRecordsFiltered());
    assertEquals(0, actualReadableCategoryList.getTotalPages());
    assertEquals(0L, actualReadableCategoryList.getRecordsTotal());
    assertTrue(actualCategories.isEmpty());
    assertSame(categories, actualCategories);
  }
}
