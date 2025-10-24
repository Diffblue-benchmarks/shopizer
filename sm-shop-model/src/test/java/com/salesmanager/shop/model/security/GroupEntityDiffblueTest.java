package com.salesmanager.shop.model.security;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class GroupEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link GroupEntity}
   *   <li>{@link GroupEntity#setName(String)}
   *   <li>{@link GroupEntity#setType(String)}
   *   <li>{@link GroupEntity#getName()}
   *   <li>{@link GroupEntity#getType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void GroupEntity.<init>()",
    "String GroupEntity.getName()",
    "String GroupEntity.getType()",
    "void GroupEntity.setName(String)",
    "void GroupEntity.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    GroupEntity actualGroupEntity = new GroupEntity();
    actualGroupEntity.setName("Name");
    actualGroupEntity.setType("Type");
    String actualName = actualGroupEntity.getName();

    // Assert
    assertEquals("Name", actualName);
    assertEquals("Type", actualGroupEntity.getType());
  }
}
