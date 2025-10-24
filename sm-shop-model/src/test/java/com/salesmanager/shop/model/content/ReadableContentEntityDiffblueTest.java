package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableContentEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableContentEntity}
   *   <li>{@link ReadableContentEntity#setDescription(ContentDescriptionEntity)}
   *   <li>{@link ReadableContentEntity#getDescription()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableContentEntity.<init>()",
    "ContentDescriptionEntity ReadableContentEntity.getDescription()",
    "void ReadableContentEntity.setDescription(ContentDescriptionEntity)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableContentEntity actualReadableContentEntity = new ReadableContentEntity();
    ContentDescriptionEntity description = new ContentDescriptionEntity();
    actualReadableContentEntity.setDescription(description);
    ContentDescriptionEntity actualDescription = actualReadableContentEntity.getDescription();

    // Assert
    assertEquals("BOX", actualReadableContentEntity.getContentType());
    assertNull(actualReadableContentEntity.getCode());
    assertEquals(0L, actualReadableContentEntity.getId().longValue());
    assertFalse(actualReadableContentEntity.isDisplayedInMenu());
    assertFalse(actualReadableContentEntity.isVisible());
    assertSame(description, actualDescription);
  }
}
