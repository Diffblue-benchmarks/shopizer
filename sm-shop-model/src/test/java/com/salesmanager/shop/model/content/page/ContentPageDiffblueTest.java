package com.salesmanager.shop.model.content.page;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ContentPageDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ContentPage}
   *   <li>{@link ContentPage#setLinkToMenu(boolean)}
   *   <li>{@link ContentPage#isLinkToMenu()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ContentPage.<init>()",
    "boolean ContentPage.isLinkToMenu()",
    "void ContentPage.setLinkToMenu(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ContentPage actualContentPage = new ContentPage();
    actualContentPage.setLinkToMenu(true);
    boolean actualIsLinkToMenuResult = actualContentPage.isLinkToMenu();

    // Assert
    assertNull(actualContentPage.getCode());
    assertNull(actualContentPage.getContentType());
    assertEquals(0L, actualContentPage.getId().longValue());
    assertFalse(actualContentPage.isVisible());
    assertTrue(actualIsLinkToMenuResult);
  }
}
