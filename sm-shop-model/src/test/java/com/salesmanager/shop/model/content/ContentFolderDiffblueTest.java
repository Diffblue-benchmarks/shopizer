package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentFolderDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ContentFolder}
   *   <li>{@link ContentFolder#setContent(List)}
   *   <li>{@link ContentFolder#setPath(String)}
   *   <li>{@link ContentFolder#getContent()}
   *   <li>{@link ContentFolder#getPath()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentFolder.<init>()",
    "List ContentFolder.getContent()",
    "String ContentFolder.getPath()",
    "void ContentFolder.setContent(List)",
    "void ContentFolder.setPath(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ContentFolder actualContentFolder = new ContentFolder();
    ArrayList<Content> content = new ArrayList<>();
    actualContentFolder.setContent(content);
    actualContentFolder.setPath("Path");
    List<Content> actualContent = actualContentFolder.getContent();

    // Assert
    assertEquals("Path", actualContentFolder.getPath());
    assertTrue(actualContent.isEmpty());
    assertSame(content, actualContent);
  }
}
