package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentSettingsDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ContentSettings}
   *   <li>{@link ContentSettings#setHttpBasePath(String)}
   *   <li>{@link ContentSettings#getHttpBasePath()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentSettings.<init>()",
    "String ContentSettings.getHttpBasePath()",
    "void ContentSettings.setHttpBasePath(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ContentSettings actualContentSettings = new ContentSettings();
    actualContentSettings.setHttpBasePath("https://example.org/example");

    // Assert
    assertEquals("https://example.org/example", actualContentSettings.getHttpBasePath());
  }
}
