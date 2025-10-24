package com.salesmanager.shop.model.content.box;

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

public class ReadableContentBoxFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ReadableContentBoxFull#setDescriptions(List)}
   *   <li>{@link ReadableContentBoxFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List ReadableContentBoxFull.getDescriptions()",
    "void ReadableContentBoxFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange
    ReadableContentBoxFull readableContentBoxFull = new ReadableContentBoxFull();
    ArrayList<ContentDescription> descriptions = new ArrayList<>();

    // Act
    readableContentBoxFull.setDescriptions(descriptions);
    List<ContentDescription> actualDescriptions = readableContentBoxFull.getDescriptions();

    // Assert
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }

  /**
   * Test new {@link ReadableContentBoxFull} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableContentBoxFull}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableContentBoxFull.<init>()"})
  public void testNewReadableContentBoxFull() {
    // Arrange and Act
    ReadableContentBoxFull actualReadableContentBoxFull = new ReadableContentBoxFull();

    // Assert
    assertEquals("BOX", actualReadableContentBoxFull.getContentType());
    assertNull(actualReadableContentBoxFull.getDescription());
    assertNull(actualReadableContentBoxFull.getCode());
    assertNull(actualReadableContentBoxFull.getDescriptions());
    assertEquals(0L, actualReadableContentBoxFull.getId().longValue());
    assertFalse(actualReadableContentBoxFull.isVisible());
  }
}
