package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableImageDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableImage}
   *   <li>{@link ReadableImage#setName(String)}
   *   <li>{@link ReadableImage#setPath(String)}
   *   <li>{@link ReadableImage#getName()}
   *   <li>{@link ReadableImage#getPath()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableImage.<init>()",
    "String ReadableImage.getName()",
    "String ReadableImage.getPath()",
    "void ReadableImage.setName(String)",
    "void ReadableImage.setPath(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableImage actualReadableImage = new ReadableImage();
    actualReadableImage.setName("Name");
    actualReadableImage.setPath("Path");
    String actualName = actualReadableImage.getName();

    // Assert
    assertEquals("Name", actualName);
    assertEquals("Path", actualReadableImage.getPath());
  }
}
