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

public class ReadableCategoryFullDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCategoryFull}
   *   <li>{@link ReadableCategoryFull#setDescriptions(List)}
   *   <li>{@link ReadableCategoryFull#getDescriptions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCategoryFull.<init>()",
    "List ReadableCategoryFull.getDescriptions()",
    "void ReadableCategoryFull.setDescriptions(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCategoryFull actualReadableCategoryFull = new ReadableCategoryFull();
    ArrayList<CategoryDescription> descriptions = new ArrayList<>();
    actualReadableCategoryFull.setDescriptions(descriptions);
    List<CategoryDescription> actualDescriptions = actualReadableCategoryFull.getDescriptions();

    // Assert
    assertNull(actualReadableCategoryFull.getParent());
    assertNull(actualReadableCategoryFull.getDescription());
    assertNull(actualReadableCategoryFull.getCode());
    assertNull(actualReadableCategoryFull.getLineage());
    assertNull(actualReadableCategoryFull.getStore());
    assertEquals(0, actualReadableCategoryFull.getDepth());
    assertEquals(0, actualReadableCategoryFull.getSortOrder());
    assertEquals(0, actualReadableCategoryFull.getProductCount());
    assertEquals(0L, actualReadableCategoryFull.getId().longValue());
    assertFalse(actualReadableCategoryFull.isFeatured());
    assertFalse(actualReadableCategoryFull.isVisible());
    assertTrue(actualReadableCategoryFull.getChildren().isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(descriptions, actualDescriptions);
  }
}
