package com.salesmanager.shop.model.security;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PermissionEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PermissionEntity}
   *   <li>{@link PermissionEntity#setId(Integer)}
   *   <li>{@link PermissionEntity#setName(String)}
   *   <li>{@link PermissionEntity#getId()}
   *   <li>{@link PermissionEntity#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PermissionEntity.<init>()",
    "Integer PermissionEntity.getId()",
    "String PermissionEntity.getName()",
    "void PermissionEntity.setId(Integer)",
    "void PermissionEntity.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PermissionEntity actualPermissionEntity = new PermissionEntity();
    actualPermissionEntity.setId(1);
    actualPermissionEntity.setName("Name");
    Integer actualId = actualPermissionEntity.getId();

    // Assert
    assertEquals("Name", actualPermissionEntity.getName());
    assertEquals(1, actualId.intValue());
  }
}
