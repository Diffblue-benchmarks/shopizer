package com.salesmanager.shop.model.content.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentDescriptionDiffblueTest {
  /**
   * Test new {@link ContentDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ContentDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentDescription.<init>()"})
  public void testNewContentDescription() {
    // Arrange and Act
    ContentDescription actualContentDescription = new ContentDescription();

    // Assert
    assertNull(actualContentDescription.getDescription());
    assertNull(actualContentDescription.getFriendlyUrl());
    assertNull(actualContentDescription.getHighlights());
    assertNull(actualContentDescription.getKeyWords());
    assertNull(actualContentDescription.getMetaDescription());
    assertNull(actualContentDescription.getName());
    assertNull(actualContentDescription.getTitle());
    assertNull(actualContentDescription.getLanguage());
    assertEquals(0L, actualContentDescription.getId().longValue());
  }
}
