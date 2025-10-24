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

public class PersistableContentPageDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableContentPage}
   *   <li>{@link PersistableContentPage#setDescriptions(List)}
   *   <li>{@link PersistableContentPage#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableContentPage.<init>()",
    "List PersistableContentPage.getDescriptions()",
    "void PersistableContentPage.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableContentPage actualPersistableContentPage = new PersistableContentPage();
    ArrayList<ContentDescription> descriptions = new ArrayList<>();
    actualPersistableContentPage.setDescriptions(descriptions);
    List<ContentDescription> actualDescriptions = actualPersistableContentPage.getDescriptions();

    // Assert
    assertNull(actualPersistableContentPage.getCode());
    assertNull(actualPersistableContentPage.getContentType());
    assertEquals(0L, actualPersistableContentPage.getId().longValue());
    assertFalse(actualPersistableContentPage.isVisible());
    assertFalse(actualPersistableContentPage.isLinkToMenu());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
