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
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableContentBox}
   *   <li>{@link ReadableContentBox#setDescription(ContentDescription)}
   *   <li>{@link ReadableContentBox#getDescription()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableContentBox.<init>()",
    "ContentDescription ReadableContentBox.getDescription()",
    "void ReadableContentBox.setDescription(ContentDescription)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableContentBox actualReadableContentBox = new ReadableContentBox();
    ContentDescription description = new ContentDescription();
    actualReadableContentBox.setDescription(description);
    ContentDescription actualDescription = actualReadableContentBox.getDescription();

    // Assert
    assertEquals("BOX", actualReadableContentBox.getContentType());
    assertNull(actualReadableContentBox.getCode());
    assertEquals(0L, actualReadableContentBox.getId().longValue());
    assertFalse(actualReadableContentBox.isVisible());
    assertSame(description, actualDescription);
  }
}
