package com.salesmanager.core.model.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PermissionCriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link PermissionCriteria#setAvailabilities(List)}
   *   <li>{@link PermissionCriteria#setAvailable(Boolean)}
   *   <li>{@link PermissionCriteria#setGroupIds(Set)}
   *   <li>{@link PermissionCriteria#setPermissionName(String)}
   *   <li>{@link PermissionCriteria#getAvailabilities()}
   *   <li>{@link PermissionCriteria#getAvailable()}
   *   <li>{@link PermissionCriteria#getGroupIds()}
   *   <li>{@link PermissionCriteria#getPermissionName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List PermissionCriteria.getAvailabilities()",
    "Boolean PermissionCriteria.getAvailable()",
    "Set PermissionCriteria.getGroupIds()",
    "String PermissionCriteria.getPermissionName()",
    "void PermissionCriteria.setAvailabilities(List)",
    "void PermissionCriteria.setAvailable(Boolean)",
    "void PermissionCriteria.setGroupIds(Set)",
    "void PermissionCriteria.setPermissionName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    PermissionCriteria permissionCriteria = new PermissionCriteria();
    ArrayList<String> availabilities = new ArrayList<>();

    // Act
    permissionCriteria.setAvailabilities(availabilities);
    permissionCriteria.setAvailable(true);
    HashSet<Integer> groupIds = new HashSet<>();
    permissionCriteria.setGroupIds(groupIds);
    permissionCriteria.setPermissionName("Permission Name");
    List<String> actualAvailabilities = permissionCriteria.getAvailabilities();
    Boolean actualAvailable = permissionCriteria.getAvailable();
    Set<Integer> actualGroupIds = permissionCriteria.getGroupIds();

    // Assert
    assertEquals("Permission Name", permissionCriteria.getPermissionName());
    assertTrue(actualAvailable);
    assertTrue(actualAvailabilities.isEmpty());
    assertTrue(actualGroupIds.isEmpty());
    assertSame(availabilities, actualAvailabilities);
    assertSame(groupIds, actualGroupIds);
  }

  /**
   * Test new {@link PermissionCriteria} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PermissionCriteria}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PermissionCriteria.<init>()"})
  public void testNewPermissionCriteria() {
    // Arrange and Act
    PermissionCriteria actualPermissionCriteria = new PermissionCriteria();

    // Assert
    assertNull(actualPermissionCriteria.getAvailable());
    assertNull(actualPermissionCriteria.getCode());
    assertNull(actualPermissionCriteria.getCriteriaOrderByField());
    assertNull(actualPermissionCriteria.getLanguage());
    assertNull(actualPermissionCriteria.getName());
    assertNull(actualPermissionCriteria.getSearch());
    assertNull(actualPermissionCriteria.getStoreCode());
    assertNull(actualPermissionCriteria.getUser());
    assertNull(actualPermissionCriteria.getPermissionName());
    assertNull(actualPermissionCriteria.getStoreIds());
    assertNull(actualPermissionCriteria.getAvailabilities());
    assertNull(actualPermissionCriteria.getGroupIds());
    assertEquals(0, actualPermissionCriteria.getMaxCount());
    assertEquals(0, actualPermissionCriteria.getStartIndex());
    assertEquals(0, actualPermissionCriteria.getStartPage());
    assertEquals(10, actualPermissionCriteria.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualPermissionCriteria.getOrderBy());
    assertTrue(actualPermissionCriteria.isLegacyPagination());
  }
}
