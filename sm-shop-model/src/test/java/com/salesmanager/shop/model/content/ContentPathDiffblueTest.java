package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentPathDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ContentPath}
   *   <li>{@link ContentPath#setPath(String)}
   *   <li>{@link ContentPath#getPath()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentPath.<init>()",
    "String ContentPath.getPath()",
    "void ContentPath.setPath(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ContentPath actualContentPath = new ContentPath();
    actualContentPath.setPath("Path");

    // Assert
    assertEquals("Path", actualContentPath.getPath());
    assertNull(actualContentPath.getContentType());
    assertNull(actualContentPath.getName());
  }
}
