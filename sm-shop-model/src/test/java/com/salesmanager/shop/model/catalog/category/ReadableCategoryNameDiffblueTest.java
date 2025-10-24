package com.salesmanager.shop.model.catalog.category;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCategoryNameDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCategoryName}
   *   <li>{@link ReadableCategoryName#setName(String)}
   *   <li>{@link ReadableCategoryName#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCategoryName.<init>()",
    "String ReadableCategoryName.getName()",
    "void ReadableCategoryName.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCategoryName actualReadableCategoryName = new ReadableCategoryName();
    actualReadableCategoryName.setName("Name");

    // Assert
    assertEquals("Name", actualReadableCategoryName.getName());
    assertNull(actualReadableCategoryName.getParent());
    assertNull(actualReadableCategoryName.getCode());
    assertNull(actualReadableCategoryName.getLineage());
    assertEquals(0, actualReadableCategoryName.getDepth());
    assertEquals(0, actualReadableCategoryName.getSortOrder());
    assertEquals(0L, actualReadableCategoryName.getId().longValue());
    assertFalse(actualReadableCategoryName.isFeatured());
    assertFalse(actualReadableCategoryName.isVisible());
  }
}
