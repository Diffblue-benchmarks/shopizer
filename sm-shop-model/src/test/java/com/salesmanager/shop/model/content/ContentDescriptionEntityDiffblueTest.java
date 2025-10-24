package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentDescriptionEntityDiffblueTest {
  /**
   * Test new {@link ContentDescriptionEntity} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ContentDescriptionEntity}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentDescriptionEntity.<init>()"})
  public void testNewContentDescriptionEntity() {
    // Arrange and Act
    ContentDescriptionEntity actualContentDescriptionEntity = new ContentDescriptionEntity();

    // Assert
    assertNull(actualContentDescriptionEntity.getDescription());
    assertNull(actualContentDescriptionEntity.getFriendlyUrl());
    assertNull(actualContentDescriptionEntity.getHighlights());
    assertNull(actualContentDescriptionEntity.getKeyWords());
    assertNull(actualContentDescriptionEntity.getMetaDescription());
    assertNull(actualContentDescriptionEntity.getName());
    assertNull(actualContentDescriptionEntity.getTitle());
    assertNull(actualContentDescriptionEntity.getLanguage());
    assertEquals(0L, actualContentDescriptionEntity.getId().longValue());
  }
}
