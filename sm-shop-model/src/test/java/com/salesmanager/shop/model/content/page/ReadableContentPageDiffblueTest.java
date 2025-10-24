package com.salesmanager.shop.model.content.page;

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

public class ReadableContentPageDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableContentPage}
   *   <li>{@link ReadableContentPage#setDescription(ContentDescription)}
   *   <li>{@link ReadableContentPage#setPath(String)}
   *   <li>{@link ReadableContentPage#getDescription()}
   *   <li>{@link ReadableContentPage#getPath()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableContentPage.<init>()",
    "ContentDescription ReadableContentPage.getDescription()",
    "String ReadableContentPage.getPath()",
    "void ReadableContentPage.setDescription(ContentDescription)",
    "void ReadableContentPage.setPath(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableContentPage actualReadableContentPage = new ReadableContentPage();
    ContentDescription description = new ContentDescription();
    actualReadableContentPage.setDescription(description);
    actualReadableContentPage.setPath("Path");
    ContentDescription actualDescription = actualReadableContentPage.getDescription();

    // Assert
    assertEquals("Path", actualReadableContentPage.getPath());
    assertNull(actualReadableContentPage.getCode());
    assertNull(actualReadableContentPage.getContentType());
    assertEquals(0L, actualReadableContentPage.getId().longValue());
    assertFalse(actualReadableContentPage.isVisible());
    assertFalse(actualReadableContentPage.isLinkToMenu());
    assertSame(description, actualDescription);
  }
}
