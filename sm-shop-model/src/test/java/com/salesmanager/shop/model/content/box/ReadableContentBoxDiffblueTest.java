package com.salesmanager.shop.model.content.box;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.content.common.ContentDescription;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableContentBoxDiffblueTest {
  /**
   * Test new {@link ReadableContentBox} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableContentBox}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableContentBox.<init>()"})
  public void testNewReadableContentBox() {
    // Arrange and Act
    ReadableContentBox actualReadableContentBox = new ReadableContentBox();

    // Assert
    assertEquals("BOX", actualReadableContentBox.getContentType());
    assertNull(actualReadableContentBox.getDescription());
    assertNull(actualReadableContentBox.getCode());
    assertEquals(0L, actualReadableContentBox.getId().longValue());
    assertFalse(actualReadableContentBox.isVisible());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ReadableContentBox#setDescription(ContentDescription)}
   *   <li>{@link ReadableContentBox#getDescription()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ContentDescription ReadableContentBox.getDescription()",
    "void ReadableContentBox.setDescription(ContentDescription)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ReadableContentBox readableContentBox = new ReadableContentBox();
    ContentDescription description = new ContentDescription();

    // Act
    readableContentBox.setDescription(description);

    // Assert
    assertSame(description, readableContentBox.getDescription());
  }
}
