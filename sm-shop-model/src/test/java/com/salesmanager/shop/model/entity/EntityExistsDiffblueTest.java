package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class EntityExistsDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link EntityExists#EntityExists()}
   *   <li>{@link EntityExists#setExists(boolean)}
   *   <li>{@link EntityExists#isExists()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EntityExists.<init>()",
    "void EntityExists.<init>(boolean)",
    "boolean EntityExists.isExists()",
    "void EntityExists.setExists(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    EntityExists actualEntityExists = new EntityExists();
    actualEntityExists.setExists(true);

    // Assert
    assertTrue(actualEntityExists.isExists());
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When {@code true}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link EntityExists#EntityExists(boolean)}
   *   <li>{@link EntityExists#setExists(boolean)}
   *   <li>{@link EntityExists#isExists()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EntityExists.<init>()",
    "void EntityExists.<init>(boolean)",
    "boolean EntityExists.isExists()",
    "void EntityExists.setExists(boolean)"
  })
  public void testGettersAndSetters_whenTrue() {
    // Arrange and Act
    EntityExists actualEntityExists = new EntityExists(true);
    actualEntityExists.setExists(true);

    // Assert
    assertTrue(actualEntityExists.isExists());
  }
}
