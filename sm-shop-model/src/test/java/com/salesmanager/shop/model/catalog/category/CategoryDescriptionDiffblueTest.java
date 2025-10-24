package com.salesmanager.shop.model.catalog.category;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CategoryDescriptionDiffblueTest {
  /**
   * Test new {@link CategoryDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link CategoryDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CategoryDescription.<init>()"})
  public void testNewCategoryDescription() {
    // Arrange and Act
    CategoryDescription actualCategoryDescription = new CategoryDescription();

    // Assert
    assertNull(actualCategoryDescription.getDescription());
    assertNull(actualCategoryDescription.getFriendlyUrl());
    assertNull(actualCategoryDescription.getHighlights());
    assertNull(actualCategoryDescription.getKeyWords());
    assertNull(actualCategoryDescription.getMetaDescription());
    assertNull(actualCategoryDescription.getName());
    assertNull(actualCategoryDescription.getTitle());
    assertNull(actualCategoryDescription.getLanguage());
    assertEquals(0L, actualCategoryDescription.getId().longValue());
  }
}
