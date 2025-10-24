package com.salesmanager.shop.model.content;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableContentEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableContentEntity}
   *   <li>{@link PersistableContentEntity#setDescriptions(List)}
   *   <li>{@link PersistableContentEntity#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableContentEntity.<init>()",
    "List PersistableContentEntity.getDescriptions()",
    "void PersistableContentEntity.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableContentEntity actualPersistableContentEntity = new PersistableContentEntity();
    ArrayList<ContentDescriptionEntity> descriptions = new ArrayList<>();
    actualPersistableContentEntity.setDescriptions(descriptions);
    List<ContentDescriptionEntity> actualDescriptions =
        actualPersistableContentEntity.getDescriptions();

    // Assert
    assertEquals("BOX", actualPersistableContentEntity.getContentType());
    assertNull(actualPersistableContentEntity.getCode());
    assertEquals(0L, actualPersistableContentEntity.getId().longValue());
    assertFalse(actualPersistableContentEntity.isDisplayedInMenu());
    assertFalse(actualPersistableContentEntity.isVisible());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
