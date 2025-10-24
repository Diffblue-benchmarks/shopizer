package com.salesmanager.core.model.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PermissionListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PermissionList}
   *   <li>{@link PermissionList#setPermissions(List)}
   *   <li>{@link PermissionList#setTotalCount(int)}
   *   <li>{@link PermissionList#getPermissions()}
   *   <li>{@link PermissionList#getTotalCount()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PermissionList.<init>()",
    "List PermissionList.getPermissions()",
    "int PermissionList.getTotalCount()",
    "void PermissionList.setPermissions(List)",
    "void PermissionList.setTotalCount(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PermissionList actualPermissionList = new PermissionList();
    ArrayList<Permission> permissions = new ArrayList<>();
    actualPermissionList.setPermissions(permissions);
    actualPermissionList.setTotalCount(3);
    List<Permission> actualPermissions = actualPermissionList.getPermissions();

    // Assert
    assertEquals(3, actualPermissionList.getTotalCount());
    assertTrue(actualPermissions.isEmpty());
    assertSame(permissions, actualPermissions);
  }
}
