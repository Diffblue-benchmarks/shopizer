package com.salesmanager.shop.model.catalog.category;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;

public class CategoryEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CategoryEntity}
   *   <li>{@link CategoryEntity#setDepth(int)}
   *   <li>{@link CategoryEntity#setFeatured(boolean)}
   *   <li>{@link CategoryEntity#setLineage(String)}
   *   <li>{@link CategoryEntity#setParent(Category)}
   *   <li>{@link CategoryEntity#setSortOrder(int)}
   *   <li>{@link CategoryEntity#setVisible(boolean)}
   *   <li>{@link CategoryEntity#getDepth()}
   *   <li>{@link CategoryEntity#getLineage()}
   *   <li>{@link CategoryEntity#getParent()}
   *   <li>{@link CategoryEntity#getSortOrder()}
   *   <li>{@link CategoryEntity#isFeatured()}
   *   <li>{@link CategoryEntity#isVisible()}
   * </ul>
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CategoryEntity.<init>()",
    "int CategoryEntity.getDepth()",
    "String CategoryEntity.getLineage()",
    "Category CategoryEntity.getParent()",
    "int CategoryEntity.getSortOrder()",
    "boolean CategoryEntity.isFeatured()",
    "boolean CategoryEntity.isVisible()",
    "void CategoryEntity.setDepth(int)",
    "void CategoryEntity.setFeatured(boolean)",
    "void CategoryEntity.setLineage(String)",
    "void CategoryEntity.setParent(Category)",
    "void CategoryEntity.setSortOrder(int)",
    "void CategoryEntity.setVisible(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CategoryEntity actualCategoryEntity = new CategoryEntity();
    actualCategoryEntity.setDepth(2);
    actualCategoryEntity.setFeatured(true);
    actualCategoryEntity.setLineage("Lineage");
    Category parent = new Category();
    parent.setCode("Code");
    parent.setId(1L);
    actualCategoryEntity.setParent(parent);
    actualCategoryEntity.setSortOrder(1);
    actualCategoryEntity.setVisible(true);
    int actualDepth = actualCategoryEntity.getDepth();
    String actualLineage = actualCategoryEntity.getLineage();
    Category actualParent = actualCategoryEntity.getParent();
    int actualSortOrder = actualCategoryEntity.getSortOrder();
    boolean actualIsFeaturedResult = actualCategoryEntity.isFeatured();
    boolean actualIsVisibleResult = actualCategoryEntity.isVisible();

    // Assert
    assertEquals("Lineage", actualLineage);
    assertNull(actualCategoryEntity.getCode());
    assertEquals(0L, actualCategoryEntity.getId().longValue());
    assertEquals(1, actualSortOrder);
    assertEquals(2, actualDepth);
    assertTrue(actualIsFeaturedResult);
    assertTrue(actualIsVisibleResult);
    assertSame(parent, actualParent);
  }
}
