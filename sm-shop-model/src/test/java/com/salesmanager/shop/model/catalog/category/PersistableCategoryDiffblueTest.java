package com.salesmanager.shop.model.catalog.category;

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

public class PersistableCategoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCategory}
   *   <li>{@link PersistableCategory#setChildren(List)}
   *   <li>{@link PersistableCategory#setDescriptions(List)}
   *   <li>{@link PersistableCategory#getChildren()}
   *   <li>{@link PersistableCategory#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCategory.<init>()",
    "List PersistableCategory.getChildren()",
    "List PersistableCategory.getDescriptions()",
    "void PersistableCategory.setChildren(List)",
    "void PersistableCategory.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCategory actualPersistableCategory = new PersistableCategory();
    ArrayList<PersistableCategory> children = new ArrayList<>();
    actualPersistableCategory.setChildren(children);
    ArrayList<CategoryDescription> descriptions = new ArrayList<>();
    actualPersistableCategory.setDescriptions(descriptions);
    List<PersistableCategory> actualChildren = actualPersistableCategory.getChildren();
    List<CategoryDescription> actualDescriptions = actualPersistableCategory.getDescriptions();

    // Assert
    assertNull(actualPersistableCategory.getParent());
    assertNull(actualPersistableCategory.getCode());
    assertNull(actualPersistableCategory.getLineage());
    assertEquals(0, actualPersistableCategory.getDepth());
    assertEquals(0, actualPersistableCategory.getSortOrder());
    assertEquals(0L, actualPersistableCategory.getId().longValue());
    assertFalse(actualPersistableCategory.isFeatured());
    assertFalse(actualPersistableCategory.isVisible());
    assertTrue(actualChildren.isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(children, actualChildren);
    assertSame(descriptions, actualDescriptions);
  }
}
