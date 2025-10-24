package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableDescriptionDiffblueTest {
  /**
   * Test new {@link ReadableDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableDescription.<init>()"})
  public void testNewReadableDescription() {
    // Arrange and Act
    ReadableDescription actualReadableDescription = new ReadableDescription();

    // Assert
    assertNull(actualReadableDescription.getDescription());
    assertNull(actualReadableDescription.getFriendlyUrl());
    assertNull(actualReadableDescription.getHighlights());
    assertNull(actualReadableDescription.getKeyWords());
    assertNull(actualReadableDescription.getMetaDescription());
    assertNull(actualReadableDescription.getName());
    assertNull(actualReadableDescription.getTitle());
    assertNull(actualReadableDescription.getLanguage());
    assertEquals(0L, actualReadableDescription.getId().longValue());
  }
}
