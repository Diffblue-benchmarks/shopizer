package com.salesmanager.shop.model.content.page;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.content.common.ContentDescription;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableContentPageFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableContentPageFull}
   *   <li>{@link ReadableContentPageFull#setDescriptions(List)}
   *   <li>{@link ReadableContentPageFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableContentPageFull.<init>()",
    "List ReadableContentPageFull.getDescriptions()",
    "void ReadableContentPageFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableContentPageFull actualReadableContentPageFull = new ReadableContentPageFull();
    ArrayList<ContentDescription> descriptions = new ArrayList<>();
    actualReadableContentPageFull.setDescriptions(descriptions);
    List<ContentDescription> actualDescriptions = actualReadableContentPageFull.getDescriptions();

    // Assert
    assertNull(actualReadableContentPageFull.getDescription());
    assertNull(actualReadableContentPageFull.getCode());
    assertNull(actualReadableContentPageFull.getContentType());
    assertNull(actualReadableContentPageFull.getPath());
    assertEquals(0L, actualReadableContentPageFull.getId().longValue());
    assertFalse(actualReadableContentPageFull.isVisible());
    assertFalse(actualReadableContentPageFull.isLinkToMenu());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
