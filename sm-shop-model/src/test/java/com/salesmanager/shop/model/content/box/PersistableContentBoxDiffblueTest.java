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

public class PersistableContentBoxDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableContentBox}
   *   <li>{@link PersistableContentBox#setDescriptions(List)}
   *   <li>{@link PersistableContentBox#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableContentBox.<init>()",
    "List PersistableContentBox.getDescriptions()",
    "void PersistableContentBox.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableContentBox actualPersistableContentBox = new PersistableContentBox();
    ArrayList<ContentDescription> descriptions = new ArrayList<>();
    actualPersistableContentBox.setDescriptions(descriptions);
    List<ContentDescription> actualDescriptions = actualPersistableContentBox.getDescriptions();

    // Assert
    assertNull(actualPersistableContentBox.getCode());
    assertNull(actualPersistableContentBox.getContentType());
    assertEquals(0L, actualPersistableContentBox.getId().longValue());
    assertFalse(actualPersistableContentBox.isVisible());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
