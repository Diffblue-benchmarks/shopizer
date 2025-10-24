package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentImageDiffblueTest {
  /**
   * Test new {@link ContentImage} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ContentImage}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ContentImage.<init>()"})
  public void testNewContentImage() {
    // Arrange and Act
    ContentImage actualContentImage = new ContentImage();

    // Assert
    assertNull(actualContentImage.getContentType());
    assertNull(actualContentImage.getName());
    assertNull(actualContentImage.getPath());
  }
}
