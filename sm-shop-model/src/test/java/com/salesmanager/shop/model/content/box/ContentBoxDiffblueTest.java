package com.salesmanager.shop.model.content.box;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentBoxDiffblueTest {
  /**
   * Test new {@link ContentBox} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ContentBox}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentBox.<init>()"})
  public void testNewContentBox() {
    // Arrange and Act
    ContentBox actualContentBox = new ContentBox();

    // Assert
    assertNull(actualContentBox.getCode());
    assertNull(actualContentBox.getContentType());
    assertEquals(0L, actualContentBox.getId().longValue());
    assertFalse(actualContentBox.isVisible());
  }
}
