package com.salesmanager.core.model.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UserCriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link UserCriteria#setActive(boolean)}
   *   <li>{@link UserCriteria#setAdminEmail(String)}
   *   <li>{@link UserCriteria#setAdminName(String)}
   *   <li>{@link UserCriteria#getAdminEmail()}
   *   <li>{@link UserCriteria#getAdminName()}
   *   <li>{@link UserCriteria#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String UserCriteria.getAdminEmail()",
    "String UserCriteria.getAdminName()",
    "boolean UserCriteria.isActive()",
    "void UserCriteria.setActive(boolean)",
    "void UserCriteria.setAdminEmail(String)",
    "void UserCriteria.setAdminName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    UserCriteria userCriteria = new UserCriteria();

    // Act
    userCriteria.setActive(true);
    userCriteria.setAdminEmail("jane.doe@example.org");
    userCriteria.setAdminName("Admin Name");
    String actualAdminEmail = userCriteria.getAdminEmail();
    String actualAdminName = userCriteria.getAdminName();

    // Assert
    assertEquals("Admin Name", actualAdminName);
    assertEquals("jane.doe@example.org", actualAdminEmail);
    assertTrue(userCriteria.isActive());
  }

  /**
   * Test new {@link UserCriteria} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link UserCriteria}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void UserCriteria.<init>()"})
  public void testNewUserCriteria() {
    // Arrange and Act
    UserCriteria actualUserCriteria = new UserCriteria();

    // Assert
    assertNull(actualUserCriteria.getCode());
    assertNull(actualUserCriteria.getCriteriaOrderByField());
    assertNull(actualUserCriteria.getLanguage());
    assertNull(actualUserCriteria.getName());
    assertNull(actualUserCriteria.getSearch());
    assertNull(actualUserCriteria.getStoreCode());
    assertNull(actualUserCriteria.getUser());
    assertNull(actualUserCriteria.getAdminEmail());
    assertNull(actualUserCriteria.getAdminName());
    assertNull(actualUserCriteria.getStoreIds());
    assertEquals(0, actualUserCriteria.getMaxCount());
    assertEquals(0, actualUserCriteria.getStartIndex());
    assertEquals(0, actualUserCriteria.getStartPage());
    assertEquals(10, actualUserCriteria.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualUserCriteria.getOrderBy());
    assertTrue(actualUserCriteria.isLegacyPagination());
    assertTrue(actualUserCriteria.isActive());
  }
}
