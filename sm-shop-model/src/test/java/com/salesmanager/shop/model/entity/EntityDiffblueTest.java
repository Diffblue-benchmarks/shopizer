package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class EntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Entity#Entity()}
   *   <li>{@link Entity#setId(Long)}
   *   <li>{@link Entity#getId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Entity.<init>()",
    "void Entity.<init>(Long)",
    "Long Entity.getId()",
    "void Entity.setId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Entity actualEntity = new Entity();
    actualEntity.setId(1L);

    // Assert
    assertEquals(1L, actualEntity.getId().longValue());
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When one.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Entity#Entity(Long)}
   *   <li>{@link Entity#setId(Long)}
   *   <li>{@link Entity#getId()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Entity.<init>()",
    "void Entity.<init>(Long)",
    "Long Entity.getId()",
    "void Entity.setId(Long)"
  })
  public void testGettersAndSetters_whenOne() {
    // Arrange and Act
    Entity actualEntity = new Entity(1L);
    actualEntity.setId(1L);

    // Assert
    assertEquals(1L, actualEntity.getId().longValue());
  }
}
