package com.salesmanager.shop.model.catalog.category;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;

public class CategoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Category}
   *   <li>{@link Category#setCode(String)}
   *   <li>{@link Category#getCode()}
   * </ul>
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Category.<init>()",
    "String Category.getCode()",
    "void Category.setCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Category actualCategory = new Category();
    actualCategory.setCode("Code");

    // Assert
    assertEquals("Code", actualCategory.getCode());
    assertEquals(0L, actualCategory.getId().longValue());
  }
}
