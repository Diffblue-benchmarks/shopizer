package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class NameEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link NameEntity}
   *   <li>{@link NameEntity#setName(String)}
   *   <li>{@link NameEntity#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void NameEntity.<init>()",
    "String NameEntity.getName()",
    "void NameEntity.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    NameEntity actualNameEntity = new NameEntity();
    actualNameEntity.setName("Name");

    // Assert
    assertEquals("Name", actualNameEntity.getName());
    assertEquals(0L, actualNameEntity.getId().longValue());
  }
}
