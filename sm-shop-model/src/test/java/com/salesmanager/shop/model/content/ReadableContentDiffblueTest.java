package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableContentDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableContent}
   *   <li>{@link ReadableContent#setContent(String)}
   *   <li>{@link ReadableContent#getContent()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableContent.<init>()",
    "String ReadableContent.getContent()",
    "void ReadableContent.setContent(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableContent actualReadableContent = new ReadableContent();
    actualReadableContent.setContent("Not all who wander are lost");

    // Assert
    assertEquals("Not all who wander are lost", actualReadableContent.getContent());
    assertNull(actualReadableContent.getContentType());
    assertNull(actualReadableContent.getName());
  }
}
